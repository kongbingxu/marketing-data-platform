package com.br.marketing.app.rule.flow.business.email;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.EmailAttachmentSaveConfig;
import com.br.marketing.infrastructure.enums.EmailSendStatusEnum;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 邮件附件保存流程
 *
 * @Author hang.zhou
 * @Date 2025/8/21
 */
@Data
public class EmailAttachmentSaveFlow extends BaseLeafRoamFlow {

    private String condition;

    private static final Logger logger = LoggerFactory.getLogger(EmailAttachmentSaveFlow.class);

    @IceIgnore
    private static final String TITLE = "【EmailAttachmentSaveFlow】";

    private static final String EXCEL_FILE_EXTENSION = ".xlsx";
    private static final String DEFAULT_PATH = "/opt/data/inloan/download/marketing/";
    private static final String EXCEL_SUBDIR = "excel";
    private static final String DATE_PATTERN = "yyyyMMdd";

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Tracing
    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            logger.warn(TITLE + "开始");
            // 获取配置
            EmailAttachmentSaveConfig config = conditionFactory.applyAndValidate(condition, EmailAttachmentSaveConfig.class);
            enhanceParams(config);

            // 创建上下文并获取数据
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);
            //获取表头数据
            HashMap<String, Object> mappingMap = config.getMappingMap();
            List<Object> headers = new ArrayList<>(mappingMap.keySet());
            List<Object> mappingHeaders = new ArrayList<>(mappingMap.values());

            // 获取邮件主题用于文件名
            String emailSubject = (String) roam.get("emailSubject");
            String apiCode = (String) roam.get(ContextItemConstants.API_CODE);

            //获取报表数据
            Object dataObj = roam.get(contextItems.get(0));
            //根据邮件类型解析数据
            Boolean isFlatten = (Integer) roam.get("isFlatten") == 0;
            List<HashMap<String, Object>> dataList = convertToDataList(isFlatten, dataObj);

            if (!CollectionUtils.isEmpty(dataList)) {
                List<List<Object>> excelDataList = new ArrayList<>();
                if (!CollectionUtils.isEmpty(mappingHeaders)) {
                    excelDataList.add(mappingHeaders);
                }

                for (Map<String, Object> data : dataList) {
                    List<Object> row = new ArrayList<>();
                    for (Object header : headers) {
                        String[] headerArr = header.toString().split("_");
                        Object originalValue = data.get(headerArr[0]);
                        Object value;
                        if (headerArr.length > 1) {
                            value = convertPercent((String) originalValue, Integer.valueOf(headerArr[1]));
                        } else {
                            value = originalValue;
                        }
                        row.add(value);
                    }
                    excelDataList.add(row);
                }

                if (StringUtils.isBlank(emailSubject)) {
                    logger.warn("{}邮件主题为空，无法创建附件", TITLE);
                    setResult(roam, EmailSendStatusEnum.FAILED);
                    return false;
                } else {
                    // 处理邮件主题中的日期占位符
                    String sendDate = DateTimeFormatter.ofPattern(DATE_PATTERN).format(LocalDate.now());
                    emailSubject = replaceDate(emailSubject, sendDate);

                    // 创建Excel文件
                    boolean success = createExcelAttachment(excelDataList, emailSubject, apiCode, roam, config);

                    if (success) {
                        logger.warn("{}附件创建成功，主题: {}, 数据条数: {}", TITLE, emailSubject, dataList.size());
                        setResult(roam, EmailSendStatusEnum.PENDING);
                    } else {
                        logger.warn("{}附件创建失败，主题: {}", TITLE, emailSubject);
                        setResult(roam, EmailSendStatusEnum.NO_ATTACHMENT);
                        return false;
                    }
                }
            } else {
                logger.warn("{}报表数据不存在，主题: {}", TITLE, emailSubject);
                setResult(roam, EmailSendStatusEnum.NO_DATA);
                return false;
            }
            logger.warn(TITLE + "结束");
        } catch (Exception e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            setResult(roam, EmailSendStatusEnum.FAILED);
            return false;
        }
        return true;
    }

    /**
     * 创建Excel附件
     */
    private boolean createExcelAttachment(
            List<List<Object>> dataList
            , String emailSubject
            , String apiCode
            , IceRoam roam
            , EmailAttachmentSaveConfig config) {
        try {
            // 构建文件路径
            String excelFileName = emailSubject + EXCEL_FILE_EXTENSION;
            String excelFilePath = getExcelFilePath(apiCode, emailSubject);

            // 确保目录存在
            File excelFile = new File(excelFilePath + File.separator + excelFileName);
            File parentDir = excelFile.getParentFile();
            if (!parentDir.exists()) {
                boolean created = parentDir.mkdirs();
                if (!created) {
                    logger.warn("{}创建目录失败: {}", TITLE, parentDir.getAbsolutePath());
                    return false;
                }
            }

            // 写入Excel文件
            EasyExcel.write(excelFilePath + File.separator + excelFileName)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet(emailSubject)
                    .doWrite(dataList);

            logger.warn("{}Excel文件创建成功: {}", TITLE, excelFilePath);
            roam.put(config.getResultName(), excelFilePath);

            return true;

        } catch (Exception e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }

    /**
     * 增强参数
     */
    private boolean enhanceParams(EmailAttachmentSaveConfig config) {
        List<String> contextItems = config.getContextItems();
        if (CollectionUtils.isEmpty(contextItems)) {
            config.setContextItems(new ArrayList<>());
        }
        return true;
    }

    /**
     * 获取基础路径
     */
    public String getPath() {
        String nfsPath = mrpCommonConfig.getNfsPath();
        return StringUtils.isBlank(nfsPath) ? DEFAULT_PATH : nfsPath;
    }

    /**
     * 获取Excel文件路径
     */
    public String getExcelFilePath(String apiCode, String emailSubject) {
        return getPath() + File.separator + emailSubject + File.separator + EXCEL_SUBDIR + File.separator + apiCode;
    }

    /**
     * 替换日期占位符
     */
    public String replaceDate(String text, String sendDate) {
        if (StringUtils.isBlank(text) || StringUtils.isBlank(sendDate)) {
            return text;
        }

        return text.replace(DATE_PATTERN, sendDate);
    }

    private List<HashMap<String, Object>> convertToDataList(Boolean isFlatten, Object dataObj) {
        List<HashMap<String, Object>> dataList = new ArrayList<>();

        if (dataObj == null) {
            return dataList;
        }
        if (dataObj instanceof List) {
            List<?> list = (List<?>) dataObj;
            if (CollectionUtils.isEmpty(list)) {
                return dataList;
            }
            if (Boolean.FALSE.equals(isFlatten)) {
                for (Object item : list) {
                    Map<String, Object> map = (Map<String, Object>) item;
                    for (Object value : map.values()) {
                        List<HashMap<String, Object>> maps = JSONObject.parseObject((String) value, new TypeReference<>() {
                        });
                        dataList.addAll(maps);
                    }
                }
            } else {
                dataList.addAll((Collection<? extends HashMap<String, Object>>) list);
            }
        }
        return dataList;
    }

    /**
     * 设置成功结果
     */
    private void setResult(IceRoam roam, EmailSendStatusEnum statusEnum) {
        roam.put("emailStatus", statusEnum);
    }

    /**
     * 小数转百分比
     *
     * @param value     原值
     * @param precision 保留小数点后位数
     * @return 百分比字符串，如果输入为null则返回null
     */
    public static String convertPercent(String value, Integer precision) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        //保留小数点后0位表示四舍五入取整
        if (precision == 0) {
            return roundToInteger(value);
        }

        try {
            double percent = Double.parseDouble(value) * 100;
            String format = "%." + precision + "f%%";
            return String.format(format, percent);
        } catch (NumberFormatException e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
        }
        return value;
    }

    /**
     * 四舍五入取整
     */
    private static String roundToInteger(String value) {
        if (value == null || value.trim().isEmpty()) {
            return value;
        }

        try {
            return String.valueOf(Math.round(Float.parseFloat(value)));
        } catch (NumberFormatException e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
        }
        return value;
    }
}

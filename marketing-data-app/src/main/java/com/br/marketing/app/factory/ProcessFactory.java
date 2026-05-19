package com.br.marketing.app.factory;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.StringUtils;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.db.mapper.ReportTaskMapper;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskActionPO;
import com.br.marketing.infrastructure.db.po.ReportTaskPO;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Description ProcessFactory
 * @Author LiXiang
 * @Date 2024-08-27
 */
@Slf4j
@Component
public class ProcessFactory {

    private static final String TITLE = "【ProcessFactory】";

    @Resource
    private ReportTaskMapper reportTaskMapper;

    public Result processByScene(String scene) {
        Result result = new Result().failure();
        try {
            IceRoam roam = new IceRoam();

            IcePack pack = new IcePack();
            pack.setScene(scene);
            pack.setRoam(roam);

            log.warn(TITLE+"MRP流程执行开始");
            Ice.syncProcess(pack);
            log.warn(TITLE+"MRP流程执行结束, pack: {}", JSONObject.toJSONString(pack));

            result.success().setDate(roam);
        } catch (Exception e) {
            log.error(TITLE+"processByScene error", e);
            return result;
        }
        return result;
    }

    public Result processByIceId(Long iceId) {
        Result result = new Result().failure();
        try {
            IceRoam roam = new IceRoam();

            IcePack pack = new IcePack();
            pack.setIceId(iceId);
            pack.setRoam(roam);

            log.warn(TITLE+"MRP流程执行开始");
            Ice.syncProcess(pack);
            log.warn(TITLE+"MRP流程执行结束, pack: {}", JSONObject.toJSONString(pack));

            result.success().setDate(roam);
        } catch (Exception e) {
            log.error(TITLE+"processByIceId error", e);
            return result;
        }
        return result;
    }

    public Result processByReportTaskId(Long reportTaskId) {
        Result result = new Result().failure();
        try {
            LambdaQueryWrapper<ReportTaskPO> wrapper = new LambdaQueryWrapper();
            wrapper.eq(ReportTaskPO::getId, reportTaskId)
                    .eq(ReportTaskPO::getIsDel, 1);

            ReportTaskPO reportTaskPO = reportTaskMapper.selectOne(wrapper);

            Integer reportType = reportTaskPO.getReportType();
            String reportRules = reportTaskPO.getReportRules();
            String actionDate = LocalDate.now().toString();
            if(StringUtils.isEmpty(reportRules)){
                return result;
            }
            JSONObject jo = JSONObject.parseObject(reportRules);
            if(jo == null){
                return result;
            }
            String statisticsScene = jo.getString("statisticsScene");
            if(StringUtils.isEmpty(statisticsScene)){
                return result;
            }

            String apiCode = "";
            Pattern pattern = Pattern.compile("\\((.*?)\\)");
            Matcher matcher = pattern.matcher(statisticsScene);
            if (matcher.find()) {
                apiCode = matcher.group(1);
            }

            IceRoam roam = new IceRoam();
            roam.put("reportTaskId", reportTaskId);
            roam.put("reportType", reportType);
            roam.put("actionDate", actionDate);
            roam.put("reportRules", reportRules);
            roam.put("apiCode", apiCode);

            IcePack pack = new IcePack();
            pack.setScene(statisticsScene);
            pack.setRoam(roam);

            log.warn(TITLE+"MRP流程执行开始, reportTaskId:{}, actionDate:{}", reportTaskId, actionDate);
            Ice.syncProcess(pack);
            log.warn(TITLE+"MRP流程执行结束, reportTaskId:{}, actionDate:{}", reportTaskId, actionDate);

            result.success().setDate(roam);
        } catch (Exception e) {
            log.error(TITLE+"processByIceId error", e);
            return result;
        }
        return result;
    }
}

package com.br.marketing.domain.pushexport.gateway;

import com.br.common.util.BrExecutors;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingtransferuser.model.entity.TransferFileTaskEntity;
import com.br.marketing.domain.pushexport.factory.PushDataMappingFactory;
import com.br.marketing.domain.pushexport.model.entity.TransferFilterDataVO;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.PushDataCollection;
import com.br.marketing.domain.pushexport.model.entity.push.PushInData;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
/**
 * 转化数据写入文件
 * @author guangxiu.li
 * @date 2024/7/1 11:14
 */
@Slf4j
public abstract class AbstractTransferFilePushGateway<S, T> implements PushGateway{

    @Resource
    private PushDataMappingFactory pushDataMappingFactory;

    @Override
    public Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        Result pushResult = push(pushDataCollection.getPushInDataList(), pushContext);
        return pushResult;
    }

    public Result push(List<TransferFilterDataVO> transferFilterData, PushContext pushContext) throws Exception{
        try {
            Writer fw = (Writer) pushContext.get("fw");
            String tableHeader = pushContext.get("tableHeader").toString();
            fw.append(tableHeader).append("\r\n");
            AtomicInteger totalSize = new AtomicInteger(0);
            ThreadPoolExecutor threadPool = BrExecutors.getThreadPool(100, 100);
            threadPool.submit(() -> {
                for(TransferFilterDataVO data :transferFilterData){
                    String[] split = tableHeader.split(",");
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < split.length ; ){
                        for (String s : split) {
                            switch (s) {
                                case "apiCode":
                                    sb.append(emptyDefault(data.getApiCode()));
                                case "custNum":
                                    sb.append(emptyDefault(data.getCustNum()));
                                case "userType":
                                    sb.append(emptyDefault(data.getUserType()));
                                case "idCard":
                                    sb.append(emptyDefault(data.getIdCard()));
                                case "name":
                                    sb.append(emptyDefault(data.getName()));
                                case "groupType":
                                    sb.append(emptyDefault(data.getGroupType()));
                                case "customName":
                                    sb.append(emptyDefault(data.getCustomName()));
                                case "ifRegister":
                                    sb.append(emptyDefault(data.getIfRegister()));
                                case "registerTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getRegisterTime())));
                                case "ifLogin":
                                    sb.append(removeMillisecond(data.getRegisterTime()));
                                case "loginTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getLoginTime())));
                                case "ifApply":
                                    sb.append(emptyDefault(data.getIfApply()));
                                case "applyDt":
                                    sb.append(removeMillisecond(emptyDefault(data.getApplyDt())));
                                case "applyTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getApplyTime())));
                                case "applyResult":
                                    sb.append(emptyDefault(data.getApplyResult()));
                                case "refuseTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getRefuseTime())));
                                case "auditTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getAuditTime())));
                                case "auditAmount":
                                    sb.append(emptyDefault(data.getAuditAmount()));
                                case "ifLent":
                                    sb.append(emptyDefault(data.getIfLent()));
                                case "lentTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getLentTime())));
                                case "lentAmount":
                                    sb.append(emptyDefault(data.getLentAmount()));
                                case "unlentAmount":
                                    sb.append(emptyDefault(data.getUnlentAmount()));
                                case "ifSettle":
                                    sb.append(emptyDefault(data.getIfSettle()));
                                case "settleTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getSettleTime())));
                                case "activity":
                                    sb.append(emptyDefault(data.getActivity()));
                                case "caseStatus":
                                    sb.append(emptyDefault(data.getCaseStatus()));
                                case "caseEffective":
                                    sb.append(emptyDefault(data.getCaseEffective()));
                                case "ifTransform":
                                    sb.append(emptyDefault(data.getIfTransform()));
                                case "transformTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getTransformTime())));
                                case "cell":
                                    sb.append(emptyDefault(data.getCellMd5()));
                                case "taskid":
                                    sb.append(emptyDefault(data.getCusBatch()));
                                case "applyProductName":
                                    sb.append(emptyDefault(data.getApplyProductName()));
                                case "pushTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getPushTime())));
                                case "applyAmount":
                                    sb.append(emptyDefault(data.getApplyAmount()));
                                case "fileName":
                                    sb.append(emptyDefault(data.getFileName()));
                                case "firstName":
                                    sb.append(emptyDefault(data.getFirstName()));
                                case "bizType":
                                    sb.append(emptyDefault(data.getBizType()));
                                case "eventTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getEventTime())));
                                case "eventType":
                                    sb.append(removeMillisecond(emptyDefault(data.getEventType())));
                                case "amountStatus":
                                    sb.append(emptyDefault(data.getAmountStatus()));
                                case "highApplyStatus":
                                    sb.append(emptyDefault(data.getHighApplyStatus()));
                                case "auditAmountGroup":
                                    sb.append(emptyDefault(data.getAuditAmountGroup()));
                                case "lentAmountGroup":
                                    sb.append(emptyDefault(data.getLentAmountGroup()));
                                case "lentType":
                                    sb.append(emptyDefault(data.getLentType()));
                                case "applyLoan":
                                    sb.append(emptyDefault(data.getApplyLoan()));
                                case "applyLoanTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getApplyLoanTime())));
                                case "applyLoanAmount":
                                    sb.append(emptyDefault(data.getApplyLoanAmount()));
                                case "channel":
                                    sb.append(emptyDefault(data.getChannel()));
                                case "raiseLimit":
                                    sb.append(emptyDefault(data.getRaiseLimit()));
                                case "raiseLimitTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getRaiseLimitTime())));
                                case "raiseLimitResult":
                                    sb.append(removeMillisecond(emptyDefault(data.getRaiseLimitResult())));
                                case "registerChannel":
                                    sb.append(emptyDefault(data.getRegisterChannel()));
                                case "loantResult":
                                    sb.append(emptyDefault(data.getLoanResult()));
                                case "raiseLimiType":
                                    sb.append(emptyDefault(data.getRaiseLimiType()));
                                case "raiseLimiSuccess":
                                    sb.append(emptyDefault(data.getRaiseLimiSuccess()));
                                case "rate":
                                    sb.append(emptyDefault(data.getRate()));
                                case "usedAmount":
                                    sb.append(emptyDefault(data.getUsedAmount()));
                                case "availableAmount":
                                    sb.append(emptyDefault(data.getAvailableAmount()));
                                case "settleRatio":
                                    sb.append(emptyDefault(data.getSettleRatio()));
                                case "recommendType":
                                    sb.append(emptyDefault(data.getRecommendType()));
                                case "convType":
                                    sb.append(emptyDefault(data.getConvType()));
                                case "isBlack":
                                    sb.append(emptyDefault(data.getIsBlack()));
                                case "blackTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getBlackTime())));
                                case "loginChannel":
                                    sb.append(emptyDefault(data.getLoginChannel()));
                                case "loanResult":
                                    sb.append(emptyDefault(data.getLoantResult()));
                                case "orderId":
                                    sb.append(emptyDefault(data.getOrderId()));
                                case "effectiveTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getEffectiveTime())));
                                case "transformTimeNew":
                                    sb.append(removeMillisecond(emptyDefault(data.getTransformTimeNew())));
                                case "lentAmountNew":
                                    sb.append(emptyDefault(data.getLentAmountNew()));
                                case "couponType":
                                    sb.append(emptyDefault(data.getCouponType()));
                                case "couponTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getCouponTime())));
                                case "orgName":
                                    sb.append(emptyDefault(data.getOrgName()));
                                case "source":
                                    sb.append(emptyDefault(data.getSource()));
                                case "insertTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getInsertTime())));
                                case "createTime":
                                    sb.append(removeMillisecond(emptyDefault(data.getCreateTime())));
                                default:
                                    i++;
                                    sb.append(",");
                                    break;
                            }
                            if (i == split.length - 1){
                                sb.append("\r\n");
                            }
                        }
                    }
                    try {
                        fw.append(sb.toString());
                        totalSize.incrementAndGet();
                    } catch (IOException e) {
                        log.error(e.getMessage(), e);
                    }
                }
            });
            threadPool.shutdown();
        } catch (IOException e) {
            log.error("转化数据文件写入错误！");
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }



    public Result<T> mappingPush(S pushInData, PushMappingRule pushMappingRule) throws Exception{
        Result mappingResult = pushDataMappingFactory.mappingPushData((PushInData) pushInData, pushMappingRule);
        if(mappingResult == null || !mappingResult.getCode().equals(ResultCode.SUCCESS) || mappingResult.getData()==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        return mappingResult;
    }

    public abstract Result push(T pushOutData) throws Exception;

    public abstract Result beforeCall(S pushInData) throws Exception;

    public abstract Result afterCall(S pushInData, T pushOutData, Result pushResult);

    private String removeMillisecond(String timeStr) {
        return timeStr.replace(":000", "");
    }

    private String emptyDefault(String value) {
        return StringUtils.isNotEmpty(value) ? value : "";
    }
}
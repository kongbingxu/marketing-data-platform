package com.br.marketing.domain.pushexport.enums;

/**
 * PushExportEnum
 * 根据枚举类型寻找推送动作gateway接口
 */
public enum PushExportEnum {

    // internal
    // ROBOT_AI
    ROBOT_AI_BLACK_LIST_PUSH_GATEWAY("robotAIBlackListPush","robotAIBlackListPushGateway"),
    ROBOT_AI_TRANSFER_PUSH_GATEWAY("robotAITransferPush","robotAITransferPushGateway"),
    // Dass
    POST_REALTIME_USER_PUSH_GATEWAY("postRealTimeUserPush","postRealTimeUserPushGateway"),

    CALL_REALTIME_USER_DATA_PUSH_GATEWAY("callRealTimeUserDataPush","callRealTimeUserDataPushGateway"),

    // Policy
    PUSH_POLICY_GATEWAY("pushPolicy","pushPolicyGateway"),

    // DataToFile
    COMMON_DATA_TO_FILE_PUSH_GATEWAY("commonDataToFilePush","commonDataToFilePushGateway"),

    // DataToFile
    TRANSFER_DATA_MQ_PUSH_GATEWAY("transferDataMqPush","transferDataMqPushGateway"),

    // external
    DIDI_SUCCESS_PUSH_GATEWAY("didiSuccessPush","diDiSuccessPushGateway"),
    DIDI_FAIL_PUSH_GATEWAY("didiFailPush","diDiFailPushGateway"),

    //延迟消息推送
    DELAY_MESSAGE_PUSH_GATEWAY("delayMessagePush","marketingDelayMessageGateway"),
    ;




    PushExportEnum(String exportName, String exportGatewayName) {
        this.exportName = exportName;
        this.exportGatewayName=exportGatewayName;
    }

    private String exportName;
    private String exportGatewayName;

    public String getExportName() {
        return exportName;
    }

    public void setExportName(String exportName) {
        this.exportName = exportName;
    }

    public String getExportGatewayName() {
        return exportGatewayName;
    }

    public void setExportGatewayName(String exportGatewayName) {
        this.exportGatewayName = exportGatewayName;
    }

    public static PushExportEnum findByExportName(String exportName){
        for(PushExportEnum e : PushExportEnum.values()){
            if(e.getExportName().equals(exportName)){
                return e;
            }
        }
        return null;
    }
}

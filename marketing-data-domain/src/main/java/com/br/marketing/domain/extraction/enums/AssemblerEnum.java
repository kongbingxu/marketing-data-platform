package com.br.marketing.domain.extraction.enums;

/**
 * AssemblerEnum
 *
 */
public enum AssemblerEnum {

    // internal
    // WAI_HU_PUSH_GATEWAY("waihuPush","waiHuPushGateway"),

    // external
    DIDI_SUCCESS_ASSEMBLER("diDiSuccessAssembler","diDiSuccessAssembler"),
    DIDI_FAIL_ASSEMBLER("diDiFailAssembler","diDiFailAssembler"),

    ZHONGBANG_TRANSFER_TO_CUSTOMER_TRANSFER_ASSEMBLER("zhongBangTransferToCustomerTransferAssembler","zhongBangTransferToCustomerTransferAssembler"),
    ZHONGBANG_TRANSFER_TO_CUSTOMER_BLACK_ASSEMBLER("zhongBangTransferToCustomerBlackAssembler","zhongBangTransferToCustomerBlackAssembler"),
    ZHONGBANG_CALL_RECORD_TO_PUSH_DAAS_ASSEMBLER("zhongBangCallRecordToPushDaasAssembler","zhongBangCallRecordToPushDaasAssembler"),

    ZHONGBANG_BLACKLIST_ASSEMBLER("zhongBangBlackListAssembler","zhongBangBlackListAssembler"),
    ZHONGBANG_TRANSFER_FILTER_ASSEMBLER("zhongBangTransferFilterAssembler","zhongBangTransferFilterAssembler"),

    NIWODAI_TRANSFER_TO_CUSTOMER_ASSEMBLER("niWoDaiTransferToCustomerAssembler","niWoDaiTransferToCustomerAssembler"),
    NIWODAI_TRANSFER_TO_POLICY_ASSEMBLER("niWoDaiTransferToPolicyAssembler","niWoDaiTransferToPolicyAssembler"),
    NIWODAI_TRANSFER_TO_POLICY_FILTER_ASSEMBLER("niWoDaiTransferToPolicyFilterAssembler","niWoDaiTransferToPolicyFilterAssembler"),
    ;

    AssemblerEnum(String assemblerName, String assemblerServiceName) {
        this.assemblerName = assemblerName;
        this.assemblerServiceName =assemblerServiceName;
    }

    private String assemblerName;
    private String assemblerServiceName;

    public String getAssemblerName() {
        return assemblerName;
    }

    public void setAssemblerName(String assemblerName) {
        this.assemblerName = assemblerName;
    }

    public String getAssemblerServiceName() {
        return assemblerServiceName;
    }

    public void setAssemblerServiceName(String assemblerServiceName) {
        this.assemblerServiceName = assemblerServiceName;
    }

    public static AssemblerEnum findByAssembleName(String assembleName){
        for(AssemblerEnum e : AssemblerEnum.values()){
            if(e.getAssemblerName().equals(assembleName)){
                return e;
            }
        }
        return null;
    }
}

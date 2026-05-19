package com.br.marketing.domain.extraction.enums;

/**
 * TransferEnum
 *
 */
public enum TransferEnum {

    // external
    COMMON_TRANSFER("commonTransfer","commonTransfer"),
    ;

    TransferEnum(String transferName, String transferServiceName) {
        this.transferName = transferName;
        this.transferServiceName =transferServiceName;
    }

    private String transferName;
    private String transferServiceName;

    public String getTransferName() {
        return transferName;
    }

    public void setTransferName(String transferName) {
        this.transferName = transferName;
    }

    public String getTransferServiceName() {
        return transferServiceName;
    }

    public void setTransferServiceName(String transferServiceName) {
        this.transferServiceName = transferServiceName;
    }

    public static TransferEnum findByName(String transferName){
        for(TransferEnum e : TransferEnum.values()){
            if(e.getTransferName().equals(transferName)){
                return e;
            }
        }
        return null;
    }
}

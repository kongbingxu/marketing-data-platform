package com.br.marketing.domain.extraction.enums;

/**
 * TransferEnum
 *
 */
public enum DeduplicateEnum {

    COMMON_DEDUPLICATE("zhongBangDeduplicate","zhongBangDeduplicate"),
    ;

    DeduplicateEnum(String deduplicateName, String deduplicateServiceName) {
        this.deduplicateName = deduplicateName;
        this.deduplicateServiceName =deduplicateServiceName;
    }

    private String deduplicateName;
    private String deduplicateServiceName;

    public String getDeduplicateName() {
        return deduplicateName;
    }

    public void setDeduplicateName(String deduplicateName) {
        this.deduplicateName = deduplicateName;
    }

    public String getDeduplicateServiceName() {
        return deduplicateServiceName;
    }

    public void setDeduplicateServiceName(String deduplicateServiceName) {
        this.deduplicateServiceName = deduplicateServiceName;
    }

    public static DeduplicateEnum findByName(String deduplicateName){
        for(DeduplicateEnum e : DeduplicateEnum.values()){
            if(e.getDeduplicateName().equals(deduplicateName)){
                return e;
            }
        }
        return null;
    }
}

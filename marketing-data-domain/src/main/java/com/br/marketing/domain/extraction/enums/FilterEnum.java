package com.br.marketing.domain.extraction.enums;

/**
 * AssemblerEnum
 *
 */
public enum FilterEnum {

    // internal
    // WAI_HU_PUSH_GATEWAY("waihuPush","waiHuPushGateway"),

    // external
    COMMON_BLACKLIST_FILTER("zhongBangBlackListFilter","zhongBangBlackListFilter"),
    ;

    FilterEnum(String filterName, String filterServiceName) {
        this.filterName = filterName;
        this.filterServiceName =filterServiceName;
    }

    private String filterName;
    private String filterServiceName;

    public String getFilterName() {
        return filterName;
    }

    public void setFilterName(String filterName) {
        this.filterName = filterName;
    }

    public String getFilterServiceName() {
        return filterServiceName;
    }

    public void setFilterServiceName(String filterServiceName) {
        this.filterServiceName = filterServiceName;
    }

    public static FilterEnum findByName(String filterName){
        for(FilterEnum e : FilterEnum.values()){
            if(e.getFilterName().equals(filterName)){
                return e;
            }
        }
        return null;
    }
}

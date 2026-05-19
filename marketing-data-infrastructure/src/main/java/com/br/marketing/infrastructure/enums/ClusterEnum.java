package com.br.marketing.infrastructure.enums;


public enum ClusterEnum {
    CLUSTER_PRE("P", "k8s-pretest"),
    CLUSTER_PROD_A("A", "k8s-prod-a"),
    CLUSTER_PROD_B("B", "k8s-prod-b"),
    CLUSTER_PROD_C("C", "k8s-prod-c"),
    CLUSTER_PROD_D("D", "k8s-prod-d");
    private final String code;
    private final String name;

    ClusterEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}

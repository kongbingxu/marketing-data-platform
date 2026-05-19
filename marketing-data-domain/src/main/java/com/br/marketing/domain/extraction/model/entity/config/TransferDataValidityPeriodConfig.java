package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class TransferDataValidityPeriodConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "judgeMethod不能为空")
    private String judgeMethod;
    private String userType;
    private String requestRelativeDate;
    private String requestDate;
    private String apiCode;
    private String outValidUserKey;
    private String resultName;
    private String cellKeyNm;

}
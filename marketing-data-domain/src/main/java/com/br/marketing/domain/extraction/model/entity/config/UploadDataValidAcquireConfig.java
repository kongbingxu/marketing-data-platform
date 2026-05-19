package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

@Data
public class UploadDataValidAcquireConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "judgeMethod不能为空")
    private String judgeMethod;
    private String userType;
    private String requestDate;

}
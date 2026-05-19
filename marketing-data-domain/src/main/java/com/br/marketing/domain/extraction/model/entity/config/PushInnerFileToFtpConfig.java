package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class PushInnerFileToFtpConfig extends ConditionConfig{

    private String filePath;

    private String fileName;

    private Integer dataType;

    @NotBlank(message = "targetPath不能为空")
    private String targetPath;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}
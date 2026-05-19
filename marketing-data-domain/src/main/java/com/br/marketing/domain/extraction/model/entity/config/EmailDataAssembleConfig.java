package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * @ClassName ReportAssembleConfig
 * @Author hang.zhou
 * @Date 2025/8/13
 */
@Data
public class EmailDataAssembleConfig extends ConditionConfig{

    private List<String> contextItems;

    private LinkedHashMap<String,Object> mappingMap;

    @NotBlank(message = "newValueItem不能为空")
    private String newValueItem;

    @NotBlank
    private String resultName;

}

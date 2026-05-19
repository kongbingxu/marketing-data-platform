package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * @ClassName EmailAttachmentSaveConfig
 * @Author hang.zhou
 * @Date 2025/8/25
 */
@Data
public class EmailAttachmentSaveConfig extends ConditionConfig{


    private List<String> contextItems;

    private LinkedHashMap<String,Object> mappingMap;

    @NotBlank
    private String resultName;

}

package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.List;

/**
 * @ClassName EmailConfig
 * @Author hang.zhou
 * @Date 2025/8/13
 */
@Data
public class EmailConfig extends ConditionConfig{

    private List<String> contextItems;

    private String nfsPath;

}

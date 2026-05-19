package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class CollectUploadAndTransferFieldConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "转化数据名不能为空")
    private String transferListName;

    // 上传数据
    private String syncListName;

    @NotBlank(message = "最终的合并数据")
    private String finalMergeData;

}
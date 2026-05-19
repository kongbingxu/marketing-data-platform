package com.br.marketing.domain.extraction.model.entity.config;

import com.br.marketing.common.util.thread.ThreadPoolConfig;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

@Data
public class DynaRangeDataExtraFileConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "sqlContent不能为空")
    private String sqlContent;

    private Integer pageSize;

    private String filePath;

    private String fileName;

    private List<String> effectiveConfig;

    private List<String> idConfig;

    @NotEmpty(message = "tableHeader不能为空")
    private List<Map<String, String>> tableHeader;

    private String tableHeaderExtend;

    @NotBlank(message = "subScene不能为空")
    private String subScene;

    private ThreadPoolConfig processPoolConfig;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}
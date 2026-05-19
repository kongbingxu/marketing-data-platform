package com.br.marketing.app.rule.flow.business.extraction;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.db.mapper.SyncConfigMapper;
import com.br.marketing.infrastructure.db.po.DataExportTaskPO;
import com.br.marketing.infrastructure.db.po.SyncConfigPO;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;

@Data
@Slf4j
public class ShortLinkApiCodeResolveFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【ShortLinkApiCodeResolveFlow】";

    @IceIgnore
    private static final Integer SHORT_LINK_SYNC_DATA_TYPE = 19;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

    @Resource
    @IceIgnore
    private SyncConfigMapper syncConfigMapper;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");

            DataExportTaskPO dataExportTaskPO = (DataExportTaskPO) roam.get("dataExportTaskPO");
            if (dataExportTaskPO == null || StringUtils.isBlank(dataExportTaskPO.getTaskName())) {
                log.warn(TITLE + "dataExportTaskPO或taskName为空，查询客户apiCode失败");
                return false;
            }

            String custApiCode = mrpCommonDynamicDbService.queryApiCodeByLinkRuleCode(dataExportTaskPO.getTaskName());
            LambdaQueryWrapper<SyncConfigPO> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(SyncConfigPO::getApiCode, custApiCode)
                    .eq(SyncConfigPO::getDataType, SHORT_LINK_SYNC_DATA_TYPE)
                    .eq(SyncConfigPO::getStatus, 1)
                    .last("limit 1");
            SyncConfigPO syncConfigPO = syncConfigMapper.selectOne(wrapper);
            if (syncConfigPO == null) {
                log.warn(TITLE + "未查询到客户SFTP配置, custApiCode: {}, dataType: {} 走通用配置",
                        custApiCode, SHORT_LINK_SYNC_DATA_TYPE);
            }else{
                roam.put("custApiCode", custApiCode);
                roam.put("dataType", SHORT_LINK_SYNC_DATA_TYPE);
                log.warn(TITLE + "查询到客户SFTP配置，使用客户apiCode: {}, dataType: {}",
                        custApiCode, SHORT_LINK_SYNC_DATA_TYPE);
            }
            return true;


        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXTRA_DATA_TO_FILE.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        } finally {
            log.warn(TITLE + "结束");
        }
    }
}

package com.br.marketing.app.rule.flow.business.transferuser;

import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferQueryEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class MarketingTransferQueryFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【MarketingTransferQueryFlow】";

    @Resource
    @IceIgnore
    private ITransferUserRepository iTransferUserRepository;

    private String condition;

    @IceIgnore
    private Expression compiledExpression;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        String apiCode = StringUtils.defaultString(roam.get("apiCode"), "");
        String requestId = StringUtils.defaultString(roam.get("requestId"), "");
        String requestDate = StringUtils.defaultString(roam.get("requestDate"), "");
        String extendSql = StringUtils.defaultString(roam.get("extendSql"), "");
        Integer indexId = Integer.parseInt(StringUtils.defaultString(roam.get("indexId"), ""));
        Integer pageSize = Integer.parseInt(StringUtils.defaultString(roam.get("pageSize"), ""));

        MarketingTransferQueryEntity entity = new MarketingTransferQueryEntity();
        List<MarketingTransferUserEntity> transferUserList = iTransferUserRepository.queryTransferUserList(entity);

        if (CollectionUtils.isEmpty(transferUserList)) {
            return false;
        }

        List<String> custNums = transferUserList.stream().map(t -> t.getCustNum()).collect(Collectors.toList());
        roam.put(ContextItemConstants.TRANSFER_USER_LIST, transferUserList);
        roam.put(ContextItemConstants.CUST_NUM_SET, custNums);
        return true;
    }

    @Override
    public void afterPropertiesSet() {
        if (StringUtils.isNotBlank(condition)) {
            this.compiledExpression = AviatorEvaluator.compile(condition, false);
        }
    }
}

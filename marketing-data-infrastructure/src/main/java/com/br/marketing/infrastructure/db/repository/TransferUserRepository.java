package com.br.marketing.infrastructure.db.repository;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.br.marketing.common.util.langutil.NumberByCustomUtils;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.common.util.orika.OrikaMapperUtils;
import com.br.marketing.infrastructure.context.DynamicTableNmContext;
import com.br.marketing.infrastructure.db.mapper.MarketingTransferInfoMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingTransferSyncMapper;
import com.br.marketing.infrastructure.db.po.MarketingTransferInfoPO;
import com.br.marketing.infrastructure.db.po.MarketingTransferSyncPO;
import com.br.marketing.infrastructure.interceptor.mybatis.DynamicTableVO;
import com.br.marketing.domain.marketingtransferuser.model.entity.CodeAndRidOfTransferEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferQueryEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransferUserRepository implements ITransferUserRepository {

    @Resource
    MarketingTransferSyncMapper marketingTransferSyncMapper;

    @Resource
    MarketingTransferInfoMapper marketingTransferInfoMapper;

    @Override
    public List<MarketingTransferUserEntity> getTransferUsersByInfoId(Long id, String reqId, String apiCode) {
        List<MarketingTransferUserEntity> res = new ArrayList<>();

        if (StringUtils.isBlank(reqId) && NumberByCustomUtils.isNotBlankByLong(id)) {
            MarketingTransferInfoPO infoPO = new LambdaQueryChainWrapper<>(marketingTransferInfoMapper)
                    .eq(MarketingTransferInfoPO::getId, id)
                    .select(MarketingTransferInfoPO::getRequestId)
                    .getEntity();
            if (infoPO != null) {
                reqId = infoPO.getRequestId();
            }
        }

        if (StringUtils.isBlank(reqId)) {
            return res;
        }

        DynamicTableNmContext.setRequestData(DynamicTableVO.build(apiCode));
        List<MarketingTransferSyncPO> list = new LambdaQueryChainWrapper<>(marketingTransferSyncMapper)
                .eq(MarketingTransferSyncPO::getRequestId, reqId)
                .list();

        if (!list.isEmpty()) {
            res = BeanUtil.copyToList(list, MarketingTransferUserEntity.class);
            // res = orikaMapperUtils.mapAsList(MarketingTransferUserEntity.class, list);
        }
        return res;
    }

    @Override
    public CodeAndRidOfTransferEntity getTransferInfoById(Long id) {
        MarketingTransferInfoPO infoPO = new LambdaQueryChainWrapper<>(marketingTransferInfoMapper)
                .eq(MarketingTransferInfoPO::getId, id)
                .select(MarketingTransferInfoPO::getRequestId
                        ,MarketingTransferInfoPO::getApiCode)
                .one();

        if(infoPO == null){
            return null;
        }
        CodeAndRidOfTransferEntity codeAndRidOfTransferEntity = new CodeAndRidOfTransferEntity();
        codeAndRidOfTransferEntity.setApiCode(infoPO.getApiCode());
        codeAndRidOfTransferEntity.setRequestId(infoPO.getRequestId());
        return codeAndRidOfTransferEntity;
    }

    @Override
    public List<MarketingTransferUserEntity> queryTransferUserList(MarketingTransferQueryEntity marketingTransferQueryEntity) {
        return null;
    }

    @Override
    public Boolean getTransferInfoPredicate(String sql) {
        int transferDataCount = marketingTransferInfoMapper.getTransferDataCount(sql);
        if (transferDataCount == 0) {
            return false;
        }

        return true;
    }
}

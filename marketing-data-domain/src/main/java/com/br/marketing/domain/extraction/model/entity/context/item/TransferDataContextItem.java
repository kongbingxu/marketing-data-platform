package com.br.marketing.domain.extraction.model.entity.context.item;

import com.br.marketing.domain.extraction.model.entity.context.AssembleContextItem;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import org.springframework.stereotype.Service;

@Service("transferDataContextItem")
public class TransferDataContextItem extends AssembleContextItem {

    @Override
    public String getItemName(){
        return "";
    }

    @Override
    public MarketingTransferUserEntity collect() {
        MarketingTransferUserEntity marketingTransferUserEntity = new MarketingTransferUserEntity();
        return marketingTransferUserEntity;
    }

}
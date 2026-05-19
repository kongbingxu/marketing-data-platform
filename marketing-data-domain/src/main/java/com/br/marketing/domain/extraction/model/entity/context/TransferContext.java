package com.br.marketing.domain.extraction.model.entity.context;

import com.br.marketing.common.util.context.CommonContext;
import lombok.Data;

import java.util.List;

@Data
public class TransferContext extends CommonContext {

    private static final String TRANSFER_SOURCE_DATA_LIST = "TRANSFER_SOURCE_DATA_LIST";

    public List getSourceDataList(){
        Object o = super.get(TRANSFER_SOURCE_DATA_LIST);
        if(o ==null || !(o instanceof List)){
            return null;
        }
        return (List) super.get(TRANSFER_SOURCE_DATA_LIST);
    }

    public List setSourceDataList(List sourceDataList){
        return (List) super.set(TRANSFER_SOURCE_DATA_LIST, sourceDataList);
    }

}
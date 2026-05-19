package com.br.marketing.domain.pushexport.model.entity.push;

import com.br.marketing.common.util.orika.MappingItem;
import lombok.Data;
import java.util.List;

@Data
public class PushMappingRule {

    private String source;
    private String target;
    private List<MappingItem> mappingList;

    public boolean check(){
        if(mappingList==null && mappingList.size()<1){
            return false;
        }
        return true;
    }
}
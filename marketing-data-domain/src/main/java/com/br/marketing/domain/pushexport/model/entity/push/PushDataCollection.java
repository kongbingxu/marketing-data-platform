package com.br.marketing.domain.pushexport.model.entity.push;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;

@Data
public class PushDataCollection<T> {

    private List<T> pushInDataList;

    private Long total;

    private Date pushTime;

    public boolean isEmpty() {
        return CollectionUtils.isEmpty(pushInDataList);
    }

    public boolean check() {
        if(CollectionUtils.isEmpty(pushInDataList)){
            return false;
        }
        return true;
    }

}
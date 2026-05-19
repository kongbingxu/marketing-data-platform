package com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input;


import com.br.marketing.common.util.StringUtils;

import java.util.ArrayList;
import java.util.List;


public class PushInfoFilterDTO {


    private String mApiCode;


    private String pushBeginTime;


    private String pushEndTime;


    private String pushInfoId;


    private String mStatus;
    private List<String> mStatusList;


    private Integer current;


    private Integer size;

    public List<String> getmStatusList() {
        if(mStatusList == null || mStatusList.size()<1){
            if(StringUtils.isNotBlank(mStatus)){
                List<String> mStatusListNew = new ArrayList<>();
                String[] split = mStatus.split(",");
                for(String item : split){
                    mStatusListNew.add(item);
                }
                this.mStatusList = mStatusListNew;
            }else{
                // do nothing
            }
        }
        return mStatusList;
    }

    public void setmStatusList(List<String> mStatusList) {
        this.mStatusList = mStatusList;
    }

    public String getmApiCode() {
        return mApiCode;
    }

    public void setmApiCode(String mApiCode) {
        this.mApiCode = mApiCode;
    }

    public String getPushBeginTime() {
        return pushBeginTime;
    }

    public void setPushBeginTime(String pushBeginTime) {
        this.pushBeginTime = pushBeginTime;
    }

    public String getPushEndTime() {
        return pushEndTime;
    }

    public void setPushEndTime(String pushEndTime) {
        this.pushEndTime = pushEndTime;
    }

    public String getPushInfoId() {
        return pushInfoId;
    }

    public void setPushInfoId(String pushInfoId) {
        this.pushInfoId = pushInfoId;
    }

    public String getmStatus() {
        return mStatus;
    }

    public void setmStatus(String mStatus) {
        this.mStatus = mStatus;
    }

    public Integer getCurrent() {
        return current;
    }

    public void setCurrent(Integer current) {
        this.current = current;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }
}

package com.br.marketing.common.util.context;

import com.br.marketing.common.constants.context.ContextItemConstants;

import java.util.List;

/**
 * ContextItemEnum
 *
 */
public enum ContextItemEnum {

    TRANSFER_USER_LIST(ContextItemConstants.TRANSFER_USER_LIST, List.class),
    ;

    private String itemName;
    private Class itemType;

    ContextItemEnum(String itemName, Class itemType) {
        this.itemName = itemName;
        this.itemType = itemType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Class getItemType() {
        return itemType;
    }

    public void setItemType(Class itemType) {
        this.itemType = itemType;
    }

    public static ContextItemEnum findByName(String itemName){
        for(ContextItemEnum e : ContextItemEnum.values()){
            if(e.getItemName().equals(itemName)){
                return e;
            }
        }
        return null;
    }
}

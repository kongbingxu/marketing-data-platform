package com.br.marketing.app.dispacher.enums;

/**
 * ProcessStrategyEnum
 */
public enum ProcessStrategyEnum {

    ONCE_TRIP("STR00000001","单次调用", "onceTripActionHandler"),
    LOOP_PAGE("STR00000002","分页循环", "loopPageActionHandler"),
    LOOP_CONDITION("STR00000003","条件循环", "loopConditionActionHandler"),
    ;

    ProcessStrategyEnum(String strategyCode, String strategyName, String strategyHandler) {
        this.strategyCode = strategyCode;
        this.strategyName = strategyName;
        this.strategyHandler = strategyHandler;
    }

    private String strategyCode;
    private String strategyName;
    private String strategyHandler;

    public String getStrategyCode() {
        return strategyCode;
    }

    public void setStrategyCode(String strategyCode) {
        this.strategyCode = strategyCode;
    }

    public String getStrategyName() {
        return strategyName;
    }

    public void setStrategyName(String strategyName) {
        this.strategyName = strategyName;
    }

    public String getStrategyHandler() {
        return strategyHandler;
    }

    public void setStrategyHandler(String strategyHandler) {
        this.strategyHandler = strategyHandler;
    }

    public static ProcessStrategyEnum findByCode(String strategyCode){
        for(ProcessStrategyEnum e : ProcessStrategyEnum.values()){
            if(e.getStrategyCode().equals(strategyCode)){
                return e;
            }
        }
        return null;
    }
}

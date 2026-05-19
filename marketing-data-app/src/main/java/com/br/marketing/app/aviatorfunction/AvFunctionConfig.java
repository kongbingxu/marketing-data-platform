package com.br.marketing.app.aviatorfunction;

import com.googlecode.aviator.AviatorEvaluator;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
@Order(value = 1)
public class AvFunctionConfig {

    @PostConstruct
    void init(){
        try {
            AviatorEvaluator.addStaticFunctions("dateHelperAv", DateHelpAvFunction.class);
            AviatorEvaluator.addStaticFunctions("jsonAv",JsonAvFunction.class);
            AviatorEvaluator.addStaticFunctions("stringUtilsAvFunction",StringUtilsAvFunction.class);
            AviatorEvaluator.addStaticFunctions("encrOrDecrFunction",EncrOrDecrFunction.class);
            AviatorEvaluator.addStaticFunctions("objectUtilAvFunction",ObjectUtilAvFunction.class);
            AviatorEvaluator.addStaticFunctions("numericalCalculationFunction",NumericalCalculationFunction.class);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}

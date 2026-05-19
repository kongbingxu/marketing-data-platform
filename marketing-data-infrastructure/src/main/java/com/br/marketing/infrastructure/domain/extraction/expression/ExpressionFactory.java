package com.br.marketing.infrastructure.domain.extraction.expression;

import org.springframework.expression.EvaluationContext;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

public class ExpressionFactory {

    public static <T, V> T parseExpression(String expression, String paramName, V paramValue, Class<T> ResultType){
        SpelExpressionParser parser = new SpelExpressionParser();
        EvaluationContext context = new StandardEvaluationContext();
        context.setVariable(paramName, paramValue);
        T parseResult = parser.parseExpression(expression).getValue(context, ResultType);
        return parseResult;
    }
}

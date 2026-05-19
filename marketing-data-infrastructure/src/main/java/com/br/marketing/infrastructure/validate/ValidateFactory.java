package com.br.marketing.infrastructure.validate;

import com.br.marketing.common.exception.ParamsCheckException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.util.Iterator;
import java.util.Set;

/**
 * @Description ValidateFactory
 * @Author LiXiang
 * @Date 2024-08-27
 */
@Service
@Slf4j
public class ValidateFactory {

    @Resource
    private Validator validator;

    public <T> boolean validate(T target) throws ParamsCheckException {
        Set<ConstraintViolation<T>> constraintViolations = validator.validate(target);
        Iterator<ConstraintViolation<T>> iterator = constraintViolations.iterator();
        while (iterator.hasNext()) {
            ConstraintViolation<T> error = iterator.next();
            String errorMessage = error.getMessage();
            throw new ParamsCheckException(errorMessage);
        }
        return true;
    }

    public <T> String validateWithInfo(T target){
        Set<ConstraintViolation<T>> constraintViolations = validator.validate(target);
        Iterator<ConstraintViolation<T>> iterator = constraintViolations.iterator();
        while (iterator.hasNext()) {
            ConstraintViolation<T> error = iterator.next();
            return error.getMessage();
        }
        return null;
    }

}

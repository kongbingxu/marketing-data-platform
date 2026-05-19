package com.br.marketing.common.exception;

import lombok.Data;

/**
 * @Description 自定义参数校验异常
 * @Author LiXiang
 * @Date 2024-09-02
 */
@Data
public class ParamsCheckException extends Exception{

    private int code;

    private String message;

    public ParamsCheckException(){
        super();
    }

    public ParamsCheckException(int code, String message){
        this.code = code;
        this.message = message;
    }

    public ParamsCheckException(String message){
        this.message = message;
    }

}

package com.br.marketing.common.result;

public class Result<T> {
    /**
     * 返回标识 1-成功；500-错误
     */
    private Integer code;

    /**
     * 返回信息
     */
    private String message;

    private T data;

    public Result setCode(Integer code) {
        this.code = code;
        return this;
    }

    public Result setDate(T data) {
        this.data = data;
        return this;
    }

    public Result setMessage(String message){
        this.message = message;
        return this;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public Result success() {
        this.code = ResultCode.SUCCESS.getValue();
        return this;
    }

    public Result failure() {
        this.code = ResultCode.FAIL.getValue();
        return this;
    }

    public boolean isSuccess() {
        return ResultCode.SUCCESS.getValue().equals(this.code);
    }
}

package com.centaline.hdc.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;


public  class ApiDataResult<T> implements Serializable {

    /**
     * 返回值 成功:<see cref="ResultCode.Success"/>
     * 其他值 查看具体约定<see cref="ResultCode"/>
     **/
    private Integer resultNo;

    /**
     * 返回类型
     **/
    private T result;

    /**
     * 描述
     **/
    private String message;

    /**
     * 总记录数
     **/
    public Integer total;

    @JsonProperty("ResultNo")
    public Integer getResultNo() {
        return resultNo;
    }

    public void setResultNo(Integer resultNo) {
        this.resultNo = resultNo;
    }

    @JsonProperty("Result")
    public T getResult() {
        return result;
    }

    public void setResult(T result) {
        this.result = result;
    }

    @JsonProperty("Message")
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @JsonProperty("Total")
    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public ApiDataResult() {
    }

    public ApiDataResult(Integer code, String message, T result) {
        this.resultNo = code;
        this.message = message;
        this.result = result;
    }

    /**
     * 成功
     **/
    public static <T> ApiDataResult<T> Success(T t) {
        return new ApiDataResult<T>(ResultCode.Success.getCode(), ResultCode.Success.getMessage(), t);
    }

    /**
     * 成功
     **/
    public static <T> ApiDataResult<T> Success(T t, String message) {
        return new ApiDataResult<T>(ResultCode.Success.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> ApiDataResult<T> Fail(String message, ResultCode resultNo, T t) {
        return new ApiDataResult<T>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> ApiDataResult<T> Fail(ResultCode resultNo, T t) {
        return new ApiDataResult<T>(resultNo.getCode(), resultNo.getMessage(), t);
    }

    /**
     * 失败
     **/
    public static <T> ApiDataResult<T> Fail(Integer code, String message, T t) {
        return new ApiDataResult<T>(code, message, t);
    }

    /**
     * 失败
     **/
    public static <Object> ApiDataResult<Object> FailObject(String message, ResultCode resultNo, Object t) {
        return new ApiDataResult<Object>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <Object> ApiDataResult<Object> FailObject(ResultCode resultNo, Object t) {
        return new ApiDataResult<Object>(resultNo.getCode(), resultNo.getMessage(), t);
    }
}
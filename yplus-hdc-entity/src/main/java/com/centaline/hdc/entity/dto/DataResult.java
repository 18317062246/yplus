package com.centaline.hdc.entity.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public  class DataResult<T> implements Serializable {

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

    public DataResult() {
    }

    public DataResult(Integer code, String message, T result) {
        this.resultNo = code;
        this.message = message;
        this.result = result;
    }

    /**
     * 成功
     **/
    public static <T> DataResult<T> Success(T t) {
        return new DataResult<T>(ResultCode.Success.getCode(), ResultCode.Success.getMessage(), t);
    }

    /**
     * 成功
     **/
    public static <T> DataResult<T> Success(T t, String message) {
        return new DataResult<T>(ResultCode.Success.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> DataResult<T> Fail(String message, ResultCode resultNo, T t) {
        return new DataResult<T>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> DataResult<T> Fail(ResultCode resultNo, T t) {
        return new DataResult<T>(resultNo.getCode(), resultNo.getMessage(), t);
    }

    /**
     * 失败
     **/
    public static <T> DataResult<T> Fail(Integer code, String message, T t) {
        return new DataResult<T>(code, message, t);
    }

    /**
     * 失败
     **/
    public static <Object> DataResult<Object> FailObject(String message, ResultCode resultNo, Object t) {
        return new DataResult<Object>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <Object> DataResult<Object> FailObject(ResultCode resultNo, Object t) {
        return new DataResult<Object>(resultNo.getCode(), resultNo.getMessage(), t);
    }

    public static  DataResult Fail(Integer code, String message) {
        return new DataResult(code, message, null);
    }
}
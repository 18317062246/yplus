package com.centaline.hdc.apidubbo.dto.response;

import com.centaline.hdc.apidubbo.dto.HdcResultCode;
import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;

import java.io.Serializable;


@DefaultSerializer(CompatibleFieldSerializer.class)
public  class HdcApiDataResult<T> implements Serializable {

    /**
     * 返回值 成功:<see cref="HdcResultCode.Success"/>
     * 其他值 查看具体约定<see cref="HdcResultCode"/>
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

    public Integer getResultNo() {
        return resultNo;
    }

    public void setResultNo(Integer resultNo) {
        this.resultNo = resultNo;
    }

    public T getResult() {
        return result;
    }

    public void setResult(T result) {
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public HdcApiDataResult() {
    }

    public HdcApiDataResult(Integer code, String message, T result) {
        this.resultNo = code;
        this.message = message;
        this.result = result;
    }

    /**
     * 成功
     **/
    public static <T> HdcApiDataResult<T> Success(T t) {
        return new HdcApiDataResult<T>(HdcResultCode.Success.getCode(), HdcResultCode.Success.getMessage(), t);
    }

    /**
     * 成功
     **/
    public static <T> HdcApiDataResult<T> Success(T t, String message) {
        return new HdcApiDataResult<T>(HdcResultCode.Success.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> HdcApiDataResult<T> Fail(String message, HdcResultCode resultNo, T t) {
        return new HdcApiDataResult<T>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> HdcApiDataResult<T> Fail(HdcResultCode resultNo, T t) {
        return new HdcApiDataResult<T>(resultNo.getCode(), resultNo.getMessage(), t);
    }

    /**
     * 失败
     **/
    public static <T> HdcApiDataResult<T> Fail(Integer code, String message, T t) {
        return new HdcApiDataResult<T>(code, message, t);
    }

    /**
     * 失败
     **/
    public static <Object> HdcApiDataResult<Object> FailObject(String message, HdcResultCode resultNo, Object t) {
        return new HdcApiDataResult<Object>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <Object> HdcApiDataResult<Object> FailObject(HdcResultCode resultNo, Object t) {
        return new HdcApiDataResult<Object>(resultNo.getCode(), resultNo.getMessage(), t);
    }
}
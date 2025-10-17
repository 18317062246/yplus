package com.centaline.hdc.entity.dto.response;

import java.io.Serializable;

/**
 * A+接口返回类
 * */
public class AplusApiResult<T> implements Serializable {
    /**
     * 是否成功
     */
    public Boolean flag;
    /**
     * 错误信息
     */
    public String errorMsg;
    /**
     * 运行时间
     */
    public String runTime;

    public T Result;
}
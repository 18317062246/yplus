package com.centaline.hdc.entity.po.aplus;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * A+接口返回类
 * */
@Data
public class AplusApiResultPo<T> implements Serializable {

    /**
     * 是否成功
     * */
    @JsonProperty("Flag")
    public Boolean flag;

    /**
     * 错误信息
     * */
    @JsonProperty("ErrorMsg")
    public String errorMsg;

    /**
     * 运行时间
     * */
    @JsonProperty("RunTime")
    public String runTime;

    @JsonProperty("Result")
    public T result;
}

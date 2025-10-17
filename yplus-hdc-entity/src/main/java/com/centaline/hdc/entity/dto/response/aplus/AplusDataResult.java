package com.centaline.hdc.entity.dto.response.aplus;

import lombok.Data;

import java.io.Serializable;

@Data
public  class AplusDataResult<T> implements Serializable {

    /**
     * 返回值 成功:<see cref="ResultCode.Success"/>
     * 其他值 查看具体约定<see cref="ResultCode"/>
     **/
    private Integer code;

    /**
     * 返回类型
     **/
    private T data;

    /**
     * 描述
     **/
    private String message;

    /**
     * 总记录数
     **/
    public boolean flag;
}
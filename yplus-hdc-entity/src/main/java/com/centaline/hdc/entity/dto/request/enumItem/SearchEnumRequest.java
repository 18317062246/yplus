package com.centaline.hdc.entity.dto.request.enumItem;

import lombok.Data;

import java.io.Serializable;

/**
*搜索枚举
**/
@Data
public class SearchEnumRequest implements Serializable {
    /**
    *是否在官网显示
    **/
    public Boolean isShow;
    public String enumName;
    public Integer enumID ;
}

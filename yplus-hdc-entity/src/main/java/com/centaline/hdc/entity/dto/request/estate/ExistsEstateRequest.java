package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
 *判断楼盘是否存在 存在true  不存在false
 **/
@Data
public class ExistsEstateRequest implements Serializable {
    /**
     * 城市ID
     **/
    public Integer cityID;
    /**
     * 城区id
     **/
    public Integer districtID;

    /**
     * 楼盘名称
     **/
    public String estateName;

    /**
     * 排除当前楼盘id
     **/
    public Integer estateID;


    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate = false;
}
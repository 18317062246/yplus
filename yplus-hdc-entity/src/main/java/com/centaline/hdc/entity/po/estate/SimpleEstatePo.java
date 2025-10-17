package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;

/**
*楼盘实体
**/
@Data
public class SimpleEstatePo implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateID;
    /**
     * 楼盘类型
     **/
    public Integer estateType;
    /**
     * 楼盘名称
     **/
    public String estateName;
    /**
     * 父楼盘ID
     **/
    public Integer parentEstateID;
    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate = false;
    /**
     * 城市id
     **/
    public Integer cityID;
    /**
     * 城市名称
     **/
    public String cityName;
    /**
     * 行政区id
     **/
    public Integer districtID;

    /**
     * 行政区名称
     **/
    public String districtName;

    /**
     * 板块id
     **/
    public Integer gscopeID;

    /**
     * 板块名称
     **/
    public String gscopeName;
    /**
     * 地理片区id
     **/
    public Integer zoneID;

    /**
     * 地理片区名称
     **/
    public String zoneName;


    /**
     * 业务行政区ID
     **/
    public Integer businessDistrictID;
    /**
     * 业务行政区名称
     **/
    public String businessDistrictName;
}
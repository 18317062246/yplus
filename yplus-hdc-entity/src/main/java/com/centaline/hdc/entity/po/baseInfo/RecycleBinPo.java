package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
*回收站
**/
@Data
public class RecycleBinPo implements Serializable {


    /**
     * 房源id
     **/
    public Long houseID;

    /**
     * 房源编号
     **/
    public String houseCode;

    /**
     * a+对应id
     **/
    public UUID aplusId;

    /**
     * 楼盘编号
     **/
    public String estateCode;

    /**
     * 住宅战区
     **/
    public Integer businessDistrictId;

    /**
     * 行政区名字
     **/
    public String businessDistrictName;

    /**
     * 地理片区id
     **/
    public Integer zoneID;

    /**
     * 地理片区名字
     **/
    public String zoneName;

    /**
     * 楼盘名
     **/
    public String estateName;

    /**
     * 栋座单元
     **/
    public String buildingName;

    /**
     * 市场级别
     **/
    public Byte marketLevel;

    /**
     * 房号
     **/
    public String roomNo;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 归属人
     **/
    public String createUserName;

    /**
     * 删除人
     **/
    public String updateUserName;

    /**
     * 删除时间(时间戳)
     **/
    public Date updateTime;

    public Integer totalCount;

    public void setAplusId(String id){
        this.aplusId = UUID.fromString(id);
    }
}
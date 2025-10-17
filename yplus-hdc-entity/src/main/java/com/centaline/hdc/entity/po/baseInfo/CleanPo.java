package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
*清洗楼盘实体
**/
@Data
public class CleanPo implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 楼盘编号
     **/
    public String estateCode;

    /**
     * 楼盘名称
     **/
    public String estateName;

    /**
     * 行政区名称
     **/
    public String districtName;

    /**
     * 片区名称
     **/
    public String zoneName;

    /**
     * 栋座名称
     **/
    public String buildingName;

    /**
     * 栋座数量
     **/
    public Integer buildingNum;

    /**
     * 房号
     **/
    public String roomNo;

    /**
     * 房间数量
     **/
    public String roomNum;

    /**
     * 导入时间(时间戳)
     **/
    public Date importTime;

    /**
     * 是否差异
     **/
    public Boolean isDifferent;
}

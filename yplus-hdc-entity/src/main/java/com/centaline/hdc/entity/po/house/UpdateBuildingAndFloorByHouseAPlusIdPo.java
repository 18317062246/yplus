package com.centaline.hdc.entity.po.house;

import lombok.Data;

/**
 * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
 **/
@Data
public class UpdateBuildingAndFloorByHouseAPlusIdPo {
    /**
     * 用电类型 民电/商电
     **/
    public String electricityType;
    /**
     * 用水类型 民水/商水
     **/
    public String waterType;
    /**
     * 楼梯类型 楼梯/电梯
     **/
    public Integer stairType;

    /**
     * 楼层ID
     **/
    public Long floorID;
    /**
     * 栋座ID
     **/
    public Long buildingID;
}

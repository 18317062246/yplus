package com.centaline.hdc.entity.po.building;

import lombok.Data;

import java.io.Serializable;

/**
 *栋座实体
 **/
@Data
public class BatchBuildingFloorPo implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 总层数
     **/
    public Integer totalFloors;
}
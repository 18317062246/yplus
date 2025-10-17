package com.centaline.hdc.entity.dto.request.buildingFloor;

import lombok.Data;

import java.io.Serializable;


/**
 * 删除楼层栋座信息
 * */
@Data
public class CheckBuildingFloorRequest implements Serializable {

    /**
     * 栋座ID
     */
    public Long buildingID;
    /**
     * 楼层名称
     */
    public String floorName;
}

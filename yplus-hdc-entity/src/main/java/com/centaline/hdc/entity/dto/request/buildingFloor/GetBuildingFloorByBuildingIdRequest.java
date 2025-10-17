package com.centaline.hdc.entity.dto.request.buildingFloor;

import lombok.Data;

import java.io.Serializable;

/**
 * 获取栋座楼层列表
 * */
@Data
public class GetBuildingFloorByBuildingIdRequest implements Serializable {

    /**
     * 栋座ID
     * */
    public  Long buildingId;
}

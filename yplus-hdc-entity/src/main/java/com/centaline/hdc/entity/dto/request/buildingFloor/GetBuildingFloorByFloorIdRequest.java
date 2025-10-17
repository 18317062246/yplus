package com.centaline.hdc.entity.dto.request.buildingFloor;

import lombok.Data;

import java.io.Serializable;

/**
 * 获取栋座楼层信息
 * */
@Data
public class GetBuildingFloorByFloorIdRequest implements Serializable {

    /**
     * 楼层ID
     * */
    public  Integer floorId;
}

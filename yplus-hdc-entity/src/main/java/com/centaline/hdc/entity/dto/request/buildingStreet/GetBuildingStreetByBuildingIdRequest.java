package com.centaline.hdc.entity.dto.request.buildingStreet;

import lombok.Data;

import java.io.Serializable;

/**
 * 根据BuildingId获取栋座街道信息
 * */
@Data
public class GetBuildingStreetByBuildingIdRequest implements Serializable {
    /**
     * 栋座Id
     * */
    public Long buildingId;
}

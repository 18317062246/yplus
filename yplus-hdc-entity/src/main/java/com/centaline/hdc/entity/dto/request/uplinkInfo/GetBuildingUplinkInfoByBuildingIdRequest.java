package com.centaline.hdc.entity.dto.request.uplinkInfo;

import lombok.Data;

import java.io.Serializable;

/**
*根据BuildingId获取栋座表附加工商写字楼信息
**/
@Data
public class GetBuildingUplinkInfoByBuildingIdRequest implements Serializable {
    /**
     * BuildingId
     **/
    public Long buildingId;
}

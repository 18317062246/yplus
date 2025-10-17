package com.centaline.hdc.entity.dto.request.station;

import lombok.Data;

import java.io.Serializable;

/**
*根据地铁站ID查找地铁站
**/
@Data
public class GetStationByIdRequest implements Serializable {
    /**
     * 地铁站ID
     **/
    public Integer stationId;
}
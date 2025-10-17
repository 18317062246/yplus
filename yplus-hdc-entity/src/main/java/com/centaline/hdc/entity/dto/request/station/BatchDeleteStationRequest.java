package com.centaline.hdc.entity.dto.request.station;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*根据地铁站ID列表批量删除地铁站
**/
@Data
public class BatchDeleteStationRequest implements Serializable {
    /**
     * 地铁站ID列表
     **/
    @ApiModelProperty(value = "地铁站ID列表", required = true)
    public List<Integer> stationIdList;
}

package com.centaline.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据线路id和站点id获取楼盘id
**/
@Data
public class EstateLineRequest implements Serializable {
    /**
     * 线路id
     **/
    @ApiModelProperty(value = "线路id", required = true)
    public Integer lineID;

    /**
     * 地铁站id
     **/
    @ApiModelProperty(value = "地铁站id", required = true)
    public Integer stationID;
}
package com.centaline.hdc.entity.dto.request.station;

import com.centaline.hdc.entity.po.baseInfo.StationPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据地铁站id更新地铁站信息
**/
@Data
public class UpdateStationRequest implements Serializable {
    /**
     * 地铁站信息
     **/
    @ApiModelProperty(value = "地铁站信息", required = true)
    public StationPo model;
}

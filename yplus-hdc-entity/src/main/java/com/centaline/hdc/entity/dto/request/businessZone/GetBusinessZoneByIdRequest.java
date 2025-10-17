package com.centaline.hdc.entity.dto.request.businessZone;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 根据城市id和片区id查询地理片区信息
 * */
@Data
public class GetBusinessZoneByIdRequest implements Serializable {
    @ApiModelProperty(value = "片区id", required = true)
    public Integer zoneId;
}

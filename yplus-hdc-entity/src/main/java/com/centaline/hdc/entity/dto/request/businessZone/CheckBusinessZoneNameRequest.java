package com.centaline.hdc.entity.dto.request.businessZone;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 检查地理片区名字是否存在
 * */
@Data
public class CheckBusinessZoneNameRequest implements Serializable {
    /**
     * 城市ID
     */
    public Integer cityId;
    /**
     * 片区名称
     */
    @ApiModelProperty(value = "片区名称",required = true)
    public String zoneName ;

    /**
     * 片区id
     */
    public Integer zoneId ;
}

package com.centaline.hdc.entity.dto.request.shopZone;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class CheckShopZoneNameRequest implements Serializable {

    /**
     * 城市ID
     */
    public Integer cityId;
    /**
     * 片区名称
     */
    @ApiModelProperty(value = "片区名称",required = true)
    public String shopZoneName;

    /**
     * 片区id
     */
    public Integer shopZoneId;

}

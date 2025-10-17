package com.centaline.hdc.entity.dto.request.shopZone;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class GetShopZoneByIdRequest implements Serializable {

    @ApiModelProperty(value = "商铺片区id", required = true)
    public Integer shopZoneId;

}

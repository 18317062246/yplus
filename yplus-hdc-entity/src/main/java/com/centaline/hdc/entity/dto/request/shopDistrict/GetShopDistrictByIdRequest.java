package com.centaline.hdc.entity.dto.request.shopDistrict;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class GetShopDistrictByIdRequest implements Serializable {

    @ApiModelProperty(value = "商铺战区id", required = true)
    public Integer shopDistrictId;

}

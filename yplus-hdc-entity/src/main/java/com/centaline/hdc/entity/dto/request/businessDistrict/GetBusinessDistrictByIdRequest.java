package com.centaline.hdc.entity.dto.request.businessDistrict;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 业务行政区id查询
 * */
@Data
public class GetBusinessDistrictByIdRequest implements Serializable {
    @ApiModelProperty(value = "业务片区id", required = true)
    public Integer businessDistrictId;
}

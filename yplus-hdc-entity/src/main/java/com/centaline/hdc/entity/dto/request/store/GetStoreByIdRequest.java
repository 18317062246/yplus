package com.centaline.hdc.entity.dto.request.store;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据门店id查找门店信息
**/
@Data
public class GetStoreByIdRequest implements Serializable {
    /**
     * 门店id
     **/
    @ApiModelProperty(value = "门店id", required = true)
    public Integer storeId;
}
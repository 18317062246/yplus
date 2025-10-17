package com.centaline.hdc.entity.dto.request.building;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BatchTransferBuildingRequest implements Serializable {
    /**
     * ID集合
     **/
    @ApiModelProperty(value = "栋座ID集合", required = true)
    public List<Long> buildingIds;

    /**
     * 目标楼盘id
     **/
    public Integer targetEstateId;

}
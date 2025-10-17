package com.centaline.hdc.entity.dto.request.building;

import com.centaline.hdc.entity.po.building.BuildingPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 栋座请求信息
 * */
@Data
public class AddBuildingRequest implements Serializable {
    /**
     * 栋座请求信息
     */
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public BuildingPo model;

}
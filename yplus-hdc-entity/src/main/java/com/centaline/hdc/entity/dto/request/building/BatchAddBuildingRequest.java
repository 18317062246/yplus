package com.centaline.hdc.entity.dto.request.building;


import com.centaline.hdc.entity.po.building.BuildingPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 栋座请求信息
 * */
@Data
public class BatchAddBuildingRequest implements Serializable {
    /**
     * 栋座信息
     */
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<BuildingPo> buildings;

    /**
     * 物业用途
     **/
    @ApiModelProperty(value = "物业用途", required = true)
    public Integer propertyUsage;
}

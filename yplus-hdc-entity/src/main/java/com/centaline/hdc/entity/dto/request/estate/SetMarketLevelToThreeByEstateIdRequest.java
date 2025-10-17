package com.centaline.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*楼盘二级市场转三级市场
**/
@Data
public class SetMarketLevelToThreeByEstateIdRequest implements Serializable {
    /**
     * 楼盘id列表
     **/
    @ApiModelProperty(value = "楼盘id列表", required = true)
    public List<Integer> estateIds;
}
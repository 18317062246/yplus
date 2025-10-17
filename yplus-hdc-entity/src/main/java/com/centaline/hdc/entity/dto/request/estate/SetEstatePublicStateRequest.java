package com.centaline.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*设置楼盘Public
**/
@Data
public class SetEstatePublicStateRequest implements Serializable {
    /**
     * 楼盘id列表
     **/
    @ApiModelProperty(value = "楼盘id列表", required = true)
    public List<Integer> estateIds;
    /**
     * 是否是公共盘
     **/
    @ApiModelProperty(value = "是否是公共盘", required = true)
    public Boolean isPublic;
}
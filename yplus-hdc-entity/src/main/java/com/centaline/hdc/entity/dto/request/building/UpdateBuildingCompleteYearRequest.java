package com.centaline.hdc.entity.dto.request.building;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*修改栋座竣工年份
**/
@Data
public class UpdateBuildingCompleteYearRequest implements Serializable {
    /**
     * 栋座id
     **/
    @ApiModelProperty(value = "栋座id信息", required = true)
    public List<Long> buildingIds;

    /**
     * 竣工年份
     **/
    public Integer completeYear;

    /**
     * 禁止新增
     */
    public Boolean denyAdd;

    /**
     * 禁止删除
     */
    public Boolean denyDelete;
}
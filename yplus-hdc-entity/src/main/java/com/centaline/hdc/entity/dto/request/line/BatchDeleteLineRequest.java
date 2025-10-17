package com.centaline.hdc.entity.dto.request.line;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*根据地铁线id列表批量删除地铁线
**/
@Data
public class BatchDeleteLineRequest implements Serializable {
    /**
     * 地铁线id列表
     **/
    @ApiModelProperty(value = "地铁线id列表", required = true)
    public List<Integer> lineIdList;
}
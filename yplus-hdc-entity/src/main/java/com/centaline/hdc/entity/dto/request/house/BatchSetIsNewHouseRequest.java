package com.centaline.hdc.entity.dto.request.house;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*批量设置一手房
**/
@Data
public class BatchSetIsNewHouseRequest implements Serializable {
    /**
     * 房间ID集合
     **/
    @ApiModelProperty(value = "房间ID集合", required = true)
    public List<Long> houseIds;
}
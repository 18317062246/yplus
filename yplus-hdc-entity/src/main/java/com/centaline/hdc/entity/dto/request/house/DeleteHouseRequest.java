package com.centaline.hdc.entity.dto.request.house;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*删除房间请求
**/
@Data
public class DeleteHouseRequest implements Serializable {
    /**
     * ID集合
     **/
    @ApiModelProperty(value = "ID集合", required = true)
    public List<Long> ids;
}

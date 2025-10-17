package com.centaline.hdc.entity.dto.request.house;

import com.centaline.hdc.entity.po.house.HousePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加房间信息
**/
@Data
public class AddHouseRequest implements Serializable {
    /**
     * 房间信息
     **/
    @ApiModelProperty(value = "房间信息", required = true)
    public HousePo model;
}
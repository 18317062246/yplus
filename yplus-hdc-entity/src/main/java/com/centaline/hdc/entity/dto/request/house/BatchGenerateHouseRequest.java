package com.centaline.hdc.entity.dto.request.house;

import com.centaline.hdc.entity.po.house.GenerateHousePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*批量生成房间请求信息
**/
@Data
public class BatchGenerateHouseRequest implements Serializable {
    /**
     * 批量生成房间信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public GenerateHousePo model;
}

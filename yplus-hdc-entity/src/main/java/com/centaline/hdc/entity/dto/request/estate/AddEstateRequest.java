package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.po.estate.EstatePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 *添加楼盘
 **/
@Data
public class AddEstateRequest implements Serializable {
    /**
     * 楼盘信息
     **/
    @ApiModelProperty(value = "楼盘信息", required = true)
    public EstatePo model;
}
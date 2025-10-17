package com.centaline.hdc.entity.dto.request.estateStreet;

import com.centaline.hdc.entity.po.estate.EstateStreetPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*添加/修改/删除小区街道
**/
@Data
public class AddOrUpdateEstateStreetRequest implements Serializable {
    /**
     * 小区ID
     **/
    public Integer estateID;
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "街道信息", required = true)
    public List<EstateStreetPo> model;
}

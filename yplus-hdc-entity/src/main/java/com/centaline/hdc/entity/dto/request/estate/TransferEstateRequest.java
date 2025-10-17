package com.centaline.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *批量转移楼盘区域
 **/
@Data
public class TransferEstateRequest implements Serializable {
    /**
     * 楼盘信息
     **/
    @ApiModelProperty(value = "楼盘信息", required = true)
    public List<Integer> ids;

    /**
     * 地理片区id
     **/
    @ApiModelProperty(value = "地理片区id", required = true)
    public Integer zoneID;

    /**
     * 板块id
     **/
    @ApiModelProperty(value = "板块id", required = true)
    public Integer gscopeID;
}

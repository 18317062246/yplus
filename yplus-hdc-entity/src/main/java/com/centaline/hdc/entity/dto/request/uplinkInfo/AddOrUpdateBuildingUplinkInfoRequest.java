package com.centaline.hdc.entity.dto.request.uplinkInfo;

import com.centaline.hdc.entity.po.building.BuildingUplinkInfoPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加/修改 栋座表附加工商写字楼信息
**/
@Data
public class AddOrUpdateBuildingUplinkInfoRequest implements Serializable {
    /**
     * 栋座表附加工商写字楼信息
     **/
    @ApiModelProperty(value = "栋座表附加工商写字楼信息", required = true)
    public BuildingUplinkInfoPo model;
}
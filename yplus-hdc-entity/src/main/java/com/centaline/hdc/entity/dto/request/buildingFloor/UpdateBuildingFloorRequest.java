package com.centaline.hdc.entity.dto.request.buildingFloor;

import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 修改楼层动作信息
 * */
@Data
public class UpdateBuildingFloorRequest implements Serializable {
    /**
     * 楼层信息 floorID 大于O  为修改
     * */
    public BuildingFloorPo model;
}

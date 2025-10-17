package com.centaline.hdc.entity.dto.request.buildingFloor;

import com.centaline.hdc.entity.po.building.GenerateBuildingFloorPo;
import lombok.Data;

import java.io.Serializable;

/**
*批量生成栋座请求信息
**/
@Data
public class BatchGenerateBuildingFloorRequest implements Serializable {
    /**
     * 批量生成栋座信息
     **/
    public GenerateBuildingFloorPo model;
}

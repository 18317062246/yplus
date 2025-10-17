package com.centaline.hdc.entity.dto.request.buildingStreet;

import com.centaline.hdc.entity.po.building.BuildingStreetPo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 添加/修改/删除栋座街道
 * */
@Data
public class AddOrUpdateBuildingStreetRequest implements Serializable {
    /**
     * 街道信息
     * */
    public List<BuildingStreetPo> model;
}

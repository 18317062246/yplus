package com.centaline.hdc.entity.po.building;

import lombok.Data;

import java.io.Serializable;

/**
 *楼层关联关系
 **/
@Data
public class BuildingMappingFloor implements Serializable {
    public Long MappingFloorID;
    public String FloorName;
    public String SearchFloor;
}

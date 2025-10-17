package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class BuildingFloorInfoView implements Serializable {
    public BuildingFloorInfoView(Long _floorID, String _floor,String _propertyUsage){
        floor=_floor;
        propertyUsage=_propertyUsage;
        floorID=_floorID;
    }

    private Long floorID;

    private String floor;

    private String propertyUsage;

    /**
     * 楼层描述
     **/
    public String floorDESC;

    public String floorName;

    /**
     * 只租不售
     **/
    public String isOnlyRent;
    /**
     * 禁止放盘
     **/
    public String noPublic;

    /**
     * 房号规则
     **/
    public String roomNoRule;


    private String estateBusinessTypeStr;

    /**
     * 楼层字典 searchFloor
     **/
    public String searchFloor;
    /**
     * 楼层字典 FloorName
     **/
    public String searchFloorName;
}

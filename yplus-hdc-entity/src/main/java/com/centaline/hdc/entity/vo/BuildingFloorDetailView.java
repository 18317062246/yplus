package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class BuildingFloorDetailView implements Serializable {

    public BuildingFloorDetailView(String _roomNoRule){
        roomNoRule=_roomNoRule;

    }

    private Integer floorID;

    private String roomNoRule;

    private Integer buildingID;
}

package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
public class RoomGroupByFloorView implements Serializable {


    private Long buildingID;

    private List<RoomInfoView> rooms;

    private String floor;




}

package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class RoomTypeView implements Serializable {
    public RoomTypeView(String _roomTypeName){
        roomTypeName=_roomTypeName;

    }

    private Integer roomTypeID;

    private String roomTypeName;
}

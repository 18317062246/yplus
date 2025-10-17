package com.centaline.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BatchEditBuildingFloorDetailRequest implements Serializable {
    private List<Integer> floorIDs;
}

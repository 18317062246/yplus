package com.centaline.hdc.entity.dto.request.buildingFloor;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 删除楼层栋座信息
 * */
@Data
public class DeleteBuildingFloorRequest implements Serializable {

    /**
     * 栋座ID 二取一
     */
    public Long buildingID;
    /**
     * 楼层ID 集合 二取一
     */
    public List<Integer> floorIds;
}

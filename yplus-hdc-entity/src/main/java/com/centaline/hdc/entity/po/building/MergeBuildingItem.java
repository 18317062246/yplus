package com.centaline.hdc.entity.po.building;

import lombok.Data;

import java.io.Serializable;

/**
 *栋座合并
 **/
@Data
public class MergeBuildingItem implements Serializable {

    public Integer targetEstateID;

    public Long targetBuildingID;

    public Long originBuildingId;
}

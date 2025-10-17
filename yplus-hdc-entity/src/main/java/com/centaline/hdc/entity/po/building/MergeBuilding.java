package com.centaline.hdc.entity.po.building;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *栋座合并
 **/
@Data
public class MergeBuilding implements Serializable {

    /**
     * 目标楼盘
     **/
    public Integer targetEstateId;
    /**
     * 源楼盘
     **/
    public Integer originEstateId;

    /**
     * 源栋座Id
     **/
    public List<Long> originBuildingIds;

    /**
     * 合并对象集合
     **/
    public List<MergeBuildingItem> mergeBuildingList ;
}

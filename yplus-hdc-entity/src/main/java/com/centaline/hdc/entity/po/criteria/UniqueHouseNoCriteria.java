package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *学校搜素
 **/
@Data
public class UniqueHouseNoCriteria implements Serializable {

    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 房间号集合
     **/
    public List<String> includedRoomNos;

    /**
     * 单元名
     **/
    public String unitName;

    /**
     * 房间产证名集合
     **/
    public List<String> includedHouseRightNames;

    /**
     * 不包含的房间id
     **/
    public List<Long> excludedHouseIds;
}

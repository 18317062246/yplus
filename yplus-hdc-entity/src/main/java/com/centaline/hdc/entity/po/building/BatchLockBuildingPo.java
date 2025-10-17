package com.centaline.hdc.entity.po.building;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *批量锁定 解锁
 **/
@Data
public class BatchLockBuildingPo implements Serializable {
    /**
     * 是否允许新增
     **/
    public Boolean denyAdd;

    /**
     * 是否允许删除
     **/
    public Boolean denyDelete;

    /**
     * 栋座id集合
     **/
    public List<Long> buildingIds;
}

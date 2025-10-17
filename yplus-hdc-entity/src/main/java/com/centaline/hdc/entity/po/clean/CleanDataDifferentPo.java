package com.centaline.hdc.entity.po.clean;

import lombok.Data;

import java.io.Serializable;

/**
*清洗工具对比结果
**/
@Data
public class CleanDataDifferentPo implements Serializable {
    /**
     * 栋座名
     **/
    public String buildingName;

    /**
     * 房号
     **/
    public String roomNo;

    /**
     * 对比结果
     **/
    public String compareResult;

    /**
     * 楼层
     **/
    public String floor;

    /**
     * 总条数
     */
    public Integer totalCount;


    public Integer totalFloor;
}
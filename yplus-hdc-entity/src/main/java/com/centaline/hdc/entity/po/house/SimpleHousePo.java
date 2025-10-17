package com.centaline.hdc.entity.po.house;

import com.centaline.hdc.entity.constants.Compare;
import lombok.Data;

import java.math.BigInteger;

/**
 *批量修改房间名称
 **/
@Data
public class SimpleHousePo {
    /**
     * 房源id
     **/
    public Long houseID;
    /**
     * 房间号
     **/
    @Compare("房间号")
    public String roomNo;

    /**
     * 房号产证名
     **/
    @Compare("房号产证名")
    public String houseRightName;
    /**
     * 楼层
     **/
    @Compare("楼层")
    public Integer floor;
    /**
     * 楼层ID 后台处理 前端不用传入
     **/
    @Compare("楼层ID")
    public Long FloorId;
}

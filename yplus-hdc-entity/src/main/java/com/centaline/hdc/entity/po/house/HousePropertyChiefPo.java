package com.centaline.hdc.entity.po.house;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

/**
*获取房间对应 房源归属人信息
**/
@Data
public class HousePropertyChiefPo implements Serializable {
    /**
     * 对应房KeyId
     **/
    public UUID houseKeyId;

    /**
     * 对应房编号
     **/
    public String propertyNo;

    /**
     * 房源归属人KeyId
     **/
    public String propertyChiefKeyId;

    /**
     * 房源归属人
     **/
    public String propertyChiefName;

    /**
     * 房源归属人部门KeyId
     **/
    public String propertyChiefDeptKeyId;

    /**
     * 房源归属人部门
     **/
    public String propertyChiefDept;
}
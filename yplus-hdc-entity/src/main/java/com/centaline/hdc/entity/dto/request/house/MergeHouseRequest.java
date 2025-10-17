package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

/**
*合并房间
**/
@Data
public class MergeHouseRequest implements Serializable {

    /**
     * 源栋座Id
     **/
    public Long originBuildingId;

    /**
     * 源房间id
     **/
    public Long originHouseId;

    /**
     * 目标房间id
     **/
    public Long targetHouseId;

    /**
     * 是否合并跟进记录
     **/
    public Boolean isMergeFollow;

    /**
     * 是否合并联系人
     **/
    public Boolean isMergeContact;

//    /**
//     * 是否合并业主查看日志
//     **/
//    public Boolean isMergeLog;
    /**
     * 实勘
     **/
    public Boolean isMergeSurvey;
    /**
     * 委托
     **/
    public Boolean isMergeEntrust;
    /**
     * 钥匙
     **/
    public Boolean isMergeKey;
    /**
     * 成交记录
     **/
    public Boolean isMergeDeal;



//    /**
//     * 归属人KeyId
//     **/
//    public String propertyChiefKeyId;
//
//    /**
//     * 归属人部门KeyId
//     **/
//    public String propertyChiefDeptKeyId;
}
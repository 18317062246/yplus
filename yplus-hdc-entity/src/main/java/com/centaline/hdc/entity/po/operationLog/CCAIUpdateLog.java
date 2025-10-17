package com.centaline.hdc.entity.po.operationLog;

import lombok.Data;
import org.joda.time.DateTime;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * 【HDC】-物业地址变更推送CCAI规则
 * */
@Data
public class CCAIUpdateLog<T> implements Serializable {

    /**
     * 屋苑ID
     */
    public Integer estateID = 0;

    /**
     * 栋座ID
     */
    public Long buildingID = 0l;
    /**
     * 房间ID
     */
    public Long houseID = 0l;
    /**
     * 变更前值
     */
    public String oldValue;
    /**
     * 变更后值
     */
    public String newValue;
    /**
     * 描述信息
     */
    public String updateLog;
    public DateTime createTime;
}
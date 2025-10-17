package com.centaline.hdc.apidubbo.dto.request;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A+��д����Ľ��������ʵ�����
 **/
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class HdcUpdateHouseInfoRequest implements Serializable {

    /**
     * 房间keyid
     **/
    public String houseKeyId;
    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;
    /**
     * 实用面积
     **/
    public BigDecimal actualArea;
    /**
     * 室
     **/
    public Integer roomNumber;
    /**
     * 厅
     **/
    public Integer hallNumber;
    /**
     * 卫
     **/
    public Integer toiletNumber;
    /**
     * 阳台
     **/
    public Integer balconyNumber;

    /**
     * 朝向KeyId
     **/
    public String directionKeyId;
    /**
     * 修改人
     **/
    public String UpdateUserName;
}
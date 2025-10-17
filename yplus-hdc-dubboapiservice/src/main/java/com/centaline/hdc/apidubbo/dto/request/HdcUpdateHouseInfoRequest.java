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
     * ����keyid
     **/
    public String houseKeyId;
    /**
     * �������
     **/
    public BigDecimal buildingArea;
    /**
     * ʵ�����
     **/
    public BigDecimal actualArea;
    /**
     * ��
     **/
    public Integer roomNumber;
    /**
     * ��
     **/
    public Integer hallNumber;
    /**
     * ��
     **/
    public Integer toiletNumber;
    /**
     * ��̨
     **/
    public Integer balconyNumber;

    /**
     * ����KeyId
     **/
    public String directionKeyId;
    /**
     * �޸���
     **/
    public String UpdateUserName;
}
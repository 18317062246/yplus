package com.centaline.hdc.apidubbo.dto.request;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;

import java.io.Serializable;


/**
*根据楼盘keyid或房间keyid 获取户型图
**/
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class HdcHouseTypeImgReguest implements Serializable {
    private static final long serialVersionUID = 5573832826736049153L;
    /**
     * 楼盘keyid
     **/
    public String estateKeyId;

    /**
     * 房间keyid
     **/
    public String houseKeyId;
    /**
     * 户型图名称 模糊匹配
     **/
    public String houseTypeName;
    /**
     * 户型
     **/
    public Integer roomNumber;
}
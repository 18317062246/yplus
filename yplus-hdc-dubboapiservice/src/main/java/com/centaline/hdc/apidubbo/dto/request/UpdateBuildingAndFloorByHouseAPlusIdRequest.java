package com.centaline.hdc.apidubbo.dto.request;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;

import java.io.Serializable;

/**
 * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
 **/
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class UpdateBuildingAndFloorByHouseAPlusIdRequest implements Serializable {
    private static final long serialVersionUID = 5573832826736049154L;
    /**
     * 房间 APlusId
     **/
    public String houseAPlusId;
    /**
     * 用电类型 民电/商电
     **/
    public String electricityType;
    /**
     * 用水类型 民水/商水
     **/
    public String waterType;
    /**
     * 楼梯类型 楼梯/电梯
     **/
    public String stairType;
}

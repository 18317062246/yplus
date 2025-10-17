package com.centaline.hdc.apidubbo.dto.request;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加户型实勘图片，关联户型图
 **/
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class HdcAddHouseTypeImgKeyPathRequest implements Serializable {
    private static final long serialVersionUID = 5573832826736049152L;
    /**
     * A+ 图片地址
     **/
    public String imgPath;
    /**
     * A+ 户型图ID
     **/
    public String aPlusHouseTypeImgKeyID;
}

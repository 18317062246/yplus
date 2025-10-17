package com.centaline.hdc.apidubbo.dto.response;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * A+返回数据
 * */
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class HdcHouseTypeImgThirdResponse implements Serializable {
    private static final long serialVersionUID = 5573832826736049155L;
    /**
     * 户型图id
     **/
    public Long houseTypeImgID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 户型图名称
     **/
    public String houseTypeName;

    /**
     * 室数
     **/
    public Integer roomNumber;

    /**
     * 厅数
     **/
    public Integer hallNumber;

    /**
     * 卫数
     **/
    public Integer toiletNumber;

    /**
     * 阳台数
     **/
    public Integer balconyNumber;

    /**
     * 厨房数
     **/
    public Integer kitchenNumber;

    /**
     * 花园数
     **/
    public Integer gardenNumber;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 分摊面积
     **/
    public BigDecimal shareArea;

    /**
     * 图片地址
     **/
    public String imgPath;

    /**
     * 户型说明
     **/
    public String houseTypeDESC;

    /**
     * 是否主力户型
     **/
    public Boolean isMain;


    /**
     * 是否标记删除
     **/
    public Boolean isDelete;

    /**
     * 创建时间
     **/
    public Date createTime;

    /**
     * 更新时间
     **/
    public Date updateTime;

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;
}

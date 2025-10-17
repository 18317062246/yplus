package com.centaline.hdc.apidubbo.dto.request;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;

import java.math.BigDecimal;

/**
 * A+新增房源的时候新增楼盘字典房间
 **/
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class HdcAddHouseRequest {
    private static final long serialVersionUID = 5573832826736049151L;
    /**
     * 栋座KeyId
     **/
    public String buildingKeyId;
    /**
     * 朝向 KeyId
     **/
    public String directionKeyId;


    /**
     * A+对应housekeyid
     **/
    public String aplusId;

    /**
     * 栋座类型
     **/
    public Integer buildingType;

    /**
     * 栋座类型名称
     **/
    public String buildingTypeName;

    /**
     * 房号规则 正则表达式
     **/
    public String houseRoomNoRule;

    /**
     * 是否特殊房号
     **/
    public Boolean isSpecialRoomNo = false;

    /**
     * 房号产证名
     **/
    public String houseRightName;

    /**
     * 房间号
     **/
    public String roomNo;

    /**
     * 单元名称
     **/
    public String unitName;

    /**
     * 特殊房号
     **/
    public String specialRoomNo;


    /**
     * 是否一手
     **/
    public Boolean isNewHouse = false;

    /**
     * 是否双拼
     **/
    public Boolean isDuplexHouse = false;

    /**
     * 房屋用途
     **/
    public Integer propertyUsage;

    /**
     * 户型图id
     **/
    public Long houseTypeImgID;

    /**
     * 分摊面积
     **/
    public BigDecimal shareArea;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 户型结构
     **/
    public Integer houseType;

    /**
     * 所在楼层
     **/
    public Integer floor;

    /**
     * 总楼层
     **/
    public Integer totalFloor;

    /**
     * 名义层
     **/
    public String floorName;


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
     * 厨房
     **/
    public Integer kitchenNumber;

    /**
     * 露台
     **/
    public String terrace;

    /**
     * 花园
     **/
    public String garden;

    /**
     * 花园数
     **/
    public Integer gardenNumber;

    /**
     * 车位
     **/
    public Integer parking;

    /**
     * 车位位置
     **/
    public String parkingLocation;

    /**
     * 数据来源
     **/
    public String dataSource;

    /**
     * 是否锁定
     **/
    public Boolean isLock = false;
    /**
     * 是否回收站
     **/
    public Boolean isRecycleBin = false;

    /**
     * 是否标记删除
     **/
    public Boolean isDelete = false;

    /**
     * 是否关联户型图
     **/
    public Boolean isHouseTypeImgLinked = false;

    /**
     * 创建用户
     **/
    public String createUserNo;

    /**
     * 创建用户名称
     **/
    public String createUserName;


    /**
     * 更新用户
     **/
    public String updateUserNo;

    /**
     * 更新用户名称
     **/
    public String updateUserName;


    /**
     * 是否允许修改房号
     **/
    public Boolean isNotUpdateRoomNo = false;

    /**
     * 起始楼层
     **/
    public Integer startFloor;

    /**
     * 是否公租房
     **/
    public Boolean isPublicHouse = false;
    /**
     * 禁止开售
     */
    public Boolean noPublicSale;
    /**
     * 禁止开租
     */
    public Boolean noPublicRent;
}

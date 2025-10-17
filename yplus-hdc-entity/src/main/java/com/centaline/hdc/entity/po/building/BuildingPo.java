package com.centaline.hdc.entity.po.building;

import com.centaline.hdc.entity.constants.Compare;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
*栋座实体
**/
@Data
public class BuildingPo implements Serializable {

    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 栋座名称
     **/
    @Compare(value = "栋座名称")
    public String buildingName;

    /**
     * 栋座产权名
     **/
    @Compare("栋座产证名")
    public String certName;

    /**
     * 物业类型  --modify zh 物业用途 2018.6.5
     **/
    public List<EnumItemPo> propertyUsages;
    /**
     * 物业用途 列表用
     **/
    public String propertyUsagesStr;

    /**
     * 栋座类型
     **/
    @Compare(value = "栋座类型", enumName = "BuildingType")
    public Integer buildingType;

    /**
     * 栋座类型 名称
     **/
    public String buildingTypeName;

    /**
     * 建筑层高类型
     **/
    public Integer floorHeightType;

    /**
     * 建筑类型
     **/
    @Compare(value = "建筑类型", enumName = "ArchitectureType")
    public Integer architectureType;

    /**
     * 建筑类型 名称
     **/

    public String architectureTypeName;


    /**
     * 单元数
     **/
    public Integer unitNumber;

    /**
     * 房间数
     **/
    public Integer roomNumber;

    /**
     * 电梯数
     **/
    @Compare("电梯数")
    public Integer elevatorNumber;

    /**
     * 电梯对应的户数
     **/
    @Compare("电梯对应的户数")
    public Integer elevatorRoomNumber;

    /**
     * 总层数
     **/
    @Compare("总层数")
    public Integer totalFloors;

    /**
     * 物业管理费
     **/
    public BigDecimal propertyManagementFee;

    /**
     * 经度
     **/
    @Compare("经度")
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     * 纬度
     **/
    @Compare("纬度")
    public BigDecimal latitudes = BigDecimal.ZERO;

    /**
     * 竣工年份
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_YEAR_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_YEAR_FORMAT, timezone = "Asia/Shanghai")
    @Compare(value = "竣工年份", pattern = JwtConstants.DATE_YEAR_FORMAT)
    public Date completeYear;

    /**
     * 栋座拥有的户型
     **/
    public String ownHouseType;

    /**
     * 楼梯类型
     **/
    @Compare(value = "楼梯类型", enumName = "StairType")
    public Integer stairType;

    /**
     * 楼梯类型 名称
     **/
    public String stairTypeName;

    /**
     * 起始层
     **/
    @Compare("起始层")
    public Integer startFloor;

    /**
     * 建筑结构
     **/
    public Integer architecturalStructure;

    /**
     * 供暖类型
     **/
    public Integer heatingType;

    /**
     * 数据来源
     **/
    public String dataSource;

    /**
     * 地下层层数
     **/
    public Integer basementFloor;

    /**
     * 禁止新增
     **/
    @Compare("禁止新增")
    public Boolean denyAdd = false;

    /**
     * 禁止修改
     **/
    public Boolean denyUpdate = false;

    /**
     * 禁止删除
     **/
    @Compare("禁止删除")
    public Boolean denyDelete = false;

    /**
     * 是否允许继承修改
     **/
    public Boolean isInheritUpdate = false;

    /**
     * 是否回收站
     **/
    public Boolean isRecycleBin = false;

    /**
     * 是否删除
     **/
    public Boolean isDelete = false;


    /**
     * 排序号
     **/
    public Integer sequence;

    /**
     * 房号规则
     **/
    public Integer roomNoRule;

    /**
     * 用电类型
     **/
    public String electricityType;

    /**
     * 用水类型
     **/
    public String waterType;

    /**
     * 产权年限
     **/
    public Integer propertyRightYears;

    /**
     * 是否公租房
     **/
    public Boolean isPublicHouse = false;

    /**
     * 端口集合
     **/
    public List<BuildingPeerCompanyEstatePo> buildingPeerCompanyEstates;

    /**
     * 学校信息集合
     **/
    public List<BuildingSchoolPo> buildingSchools;


    /**
     * 学校信息集合
     **/
    public String schoolNameStr;

    /**
     * 学校楼盘对应关系
     **/
    public List<Integer> schoolIds;

    /**
     * 创建用户
     **/
    public String createUserNo;

    /**
     * 创建用户名称
     **/
    public String createUserName;

    /**
     * 创建时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新用户
     **/
    public String updateUserNo;

    /**
     * 更新用户名称
     **/
    public String updateUserName;

    /**
     * 更新时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    /**
     * 名称全拼音
     **/
    public String buildingNameFullPY;
    /**
     * 名称首拼
     **/
    public String buildingNameFirstPY;
    /**
     * 物业管理费
     **/
    public String propertyManagementFeeDesc;

    /**
     * 名称首拼
     **/
    public String certNameFirstPY;
    /**
     * 占用面积
     **/
    public Integer buildingArea;
    /**
     * 禁止修改
     **/
    public Boolean denyUpdateFloor = false;
    /**
     * 附加工商写字楼信息
     **/
    public BuildingUplinkInfoPo uplinkInfo;
    /**
     * 楼盘业务类型1：住宅，2：写字楼，3：商铺
     **/
    public String estateBusinessTypeStr;

    /**
     * 空调开放时间 取楼层集合去重
     **/
    public String airConditioningOpenTimeStr;
    /**
     * 空调费  取楼层集合去重
     **/
    public String airFeeDescStr;
    /**
     * 禁止开售
     */
    public Boolean noPublicSale;
    /**
     * 禁止开租
     */
    public Boolean noPublicRent;
}
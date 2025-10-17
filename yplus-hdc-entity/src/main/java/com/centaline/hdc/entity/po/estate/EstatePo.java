package com.centaline.hdc.entity.po.estate;

import com.centaline.hdc.entity.constants.Compare;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
*楼盘实体
**/
@Data
public class EstatePo implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateID;


    /**
     * 关联楼盘 用于DB修改
     **/
    public List<Integer> subEstateIds;

    /**
     * 关联楼盘 用于前端展示
     **/
    public List<SimpleEstatePo> subEstateInfo;

    /**
     * 城市id
     **/
    public Integer cityID;
    /**
     * 城市名称
     **/
    public String cityName;

    /**
     * 行政区
     **/
    public Integer districtID;

    /**
     * 行政区
     **/
    public String districtName;

    /**
     * 板块id
     **/
    public Integer gscopeID;

    /**
     * 板块名称
     **/
    public String gscopeName;

    /**
     * 住宅战区
     **/
    public Integer businessDistrictID;
    /**
     * 住宅战区  Name
     **/
    public String businessDistrictName;


    /**
     * 住宅片区
     **/
    public Integer zoneID;

    /**
     * 住宅片区
     **/
    public String zoneName;

    /**
     * 写字楼战区
     **/
    public Integer officeDistrictID;

    /**
     * 写字楼战区
     **/
    public String officeDistrictName;
    /**
     * 写字楼片区
     **/
    public Integer officeZoneID;

    /**
     * 写字楼片区
     **/
    public String officeZoneName;

    /**
     * 工商铺战区
     **/
    public Integer shopDistrictID;

    /**
     * 工商铺战区
     **/
    public String shopDistrictName;
    /**
     * 工商铺片区
     **/
    public Integer shopZoneID;

    /**
     * 工商铺片区
     **/
    public String shopZoneName;

    /**
     * 街道ID
     **/
    public Integer streetID;

    /**
     * 街道名称
     **/
    public String streetName;
    /**
     * 楼盘类型
     **/
    public Integer estateType;
    /**
     * 楼盘名称
     **/
    @Compare(value = "楼盘名称")
    public String estateName;

    /**
     * 楼盘名称全拼
     **/
    public String estateNameFullPY;

    /**
     * 楼盘名称简拼
     **/
    public String estateNameFirstPY;
    /**
     * 楼盘别名
     **/
    @Compare("楼盘别名")
    public String estateAlias;

    /**
     * 产证名称
     **/
    @Compare("楼盘产证名称")
    public String certName;

    /**
     * 楼盘产权名称全拼
     **/
    public String certNameFullPY;

    /**
     * 楼盘产权名称简拼
     **/
    public String certNameFirstPY;


    /**
     * 产权性质
     **/
    public List<Integer> propertyRightList;

    /**
     * 物业用途 详情用
     **/
    public List<EnumItemPo> propertyUsages;

    /**
     * 物业用途 列表用
     **/
    public String propertyUsagesStr;

    /**
     * 小区学校数量 列表用，详情用 estateSchools
     */
    public Integer schoolCount;
    /**
     * 默认图片 详情用
     */
    public EstateImgPo defaultImg;
    /**
     * 建筑类型
     **/
    @Compare(value = "建筑类型" ,enumName ="ArchitectureType")
    public Integer architectureType;
    /**
     * 供暖类型
     **/
    @Compare(value = "供暖类型",enumName = "HeatingType")
    public Integer heatingType;

    /**
     * 楼盘编码
     **/
    public String estateCode;


    /**
     * 房号规则 正则表达式
     **/
    public String houseRoomNoRule;


    /**
     * 建筑面积
     **/
    @Compare("建筑面积")
    public BigDecimal buildingArea;

    /**
     * 产证地址
     **/
    @Compare("产证地址")
    public String certAddress;

    /**
     * 概要地址
     **/
    public String generalAddress;

    /**
     * 详细地址
     **/
    @Compare("详细地址")
    public String detailAddress;

    /**
     * 详细地址 20230807修改 上海存在多个地址
     * 编辑时需要传入 ID,estateid,addressid,Address
     * 新增时关联楼盘的地址需要传入 AddressID,Address
     **/
    public List<EstateAddressPo> detailAddressList;
    /**
     * 房企名称
     **/
    @Compare("房企名称")
    public String developer;
    /**
     * 其他房企名称名称
     **/
    public String developerOther;

    /**
     * 物业公司
     **/
    @Compare(value = "物业公司")
    public String propertyCompany;

    /**
     * 物业电话
     **/
    @Compare("物业电话")
    public String propertyCompanyTel;

    /**
     * 物业费
     **/
    public BigDecimal propertyManagementFee;

    /**
     * 广告设计
     **/
    public String advertisingDesign;

    /**
     * 装修情况(新盘)
     **/
    public Integer decorationSituation;

    /**
     * 建筑设计公司
     **/
    public String designCompany;

    /**
     * 景观设计公司
     **/
    public String landscapeCompany;

    /**
     * 建筑公司
     **/
    public String constructionCompany;

    /**
     * 车位比例
     **/
    public String parkingProportion;

    /**
     * 停车位
     **/
    @Compare("车位数量")
    public String parkingSpace;

    /**
     * 停车费
     **/
    @Compare("停车费")
    public BigDecimal parkingFee;

    /**
     * 停车费
     **/
    @Compare("停车费")
    public String parkingFeeDesc;

    /**
     * 宗地号
     **/
    @Compare("宗地号")
    public String landNumber;

    /**
     * 绿化率
     **/
    @Compare(value = "绿化率")
    public BigDecimal greeningRate;

    /**
     * 容积率
     **/
    @Compare(value = "容积率")
    public BigDecimal floorRate;

    /**
     * 合同文号
     **/
    public String contractNumber;

    /**
     * 交楼日期
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date handoverDate;

    /**
     * 开盘日期
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date openingDate;

    /**
     * 土地用途
     **/
    @Compare(value = "土地用途",enumName = "LandUsage")
    public Integer landUsage;

    /**
     * 批地日期
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date landApproveDate;

    /**
     * 占地面积
     **/
    @Compare("占地面积")
    public BigDecimal coverArea;

    /**
     * 产权年限
     **/
    @Compare("产权年限")
    public Integer propertyRightYears;

    /**
     * 竣工年份
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_YEAR_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_YEAR_FORMAT, timezone = "Asia/Shanghai")
    @Compare(value = "竣工年代",pattern = JwtConstants.DATE_YEAR_FORMAT)
    public Date completedYear;
    /**
     * 所有栋座竣工年份集合转换的字符串  AMAX-1468
     **/
    public String completedYearStr;

    /**
     * 经度
     **/
    @Compare(value = "经度")
    public BigDecimal longitudes = BigDecimal.ZERO;


    /**
     * 纬度
     **/
    @Compare(value = "纬度")
    public BigDecimal latitudes = BigDecimal.ZERO;

    /**
     * 栋座总数
     **/
    @Compare(value = "商业总层")
    public Integer buildingNumber;

    /**
     * 总户数
     **/
    public Integer propertyNumber;

    /**
     * 楼盘均价
     **/
    @Compare("指导均价")
    public BigDecimal avgPrice;

    /**
     * 最小均价
     **/
    public BigDecimal minAvgPrice;

    /**
     * 最大均价
     **/
    public BigDecimal maxAvgPrice;

    /**
     * 最小面积
     **/
    public BigDecimal minArea;

    /**
     * 最大面积
     **/
    public BigDecimal maxArea;

    /**
     * 主力面积
     **/
    public BigDecimal mainArea;

    /**
     * 主力总价
     **/
    public BigDecimal mainTotalPrice;

    /**
     * 建筑风格
     **/
    public String architecturalStyle;

    /**
     * 是否户型图锁定
     **/
    @Compare("户型图锁定")
    public Boolean isHouseTypeImgLock = false;

    /**
     * 是否动态楼盘
     **/
    public Boolean isDynamicEstate = false;

    /**
     * 是否豪宅盘
     **/
    public Boolean IsLuxurious = false;

    /**
     * 是否公盘
     **/
    public Boolean isPublic = false;

    /**
     * 禁止放盘
     **/
    public Boolean noPublic = false;

    /**
     * 梯户楼
     **/
    public Integer elevatorUnitNumber;

    /**
     * 预售许可证
     **/
    public String preSaleLicense;

    /**
     * 房号规则
     **/
    @Compare(value = "房号规则",enumName = "RoomNoRule")
    public Integer roomNoRule;

    /**
     * 房号规则name
     **/
    public String roomNoRuleName;

    /**
     * 售楼地址
     **/
    public String saleAddress;

    /**
     * 售楼电话
     **/
    public String saleTEL;

    /**
     * 数据来源
     **/
    public String dataSource;

    /**
     * 楼盘类别 一手：2 二手：3
     **/
    public Byte marketLevel;

    /**
     * 是否官网显示
     **/
    @Compare("官网显示")
    public Boolean showInWeb = false;

    /**
     * 清洗后是否锁定
     **/
    public Boolean isLock = false;

    /**
     * 是否锁定
     **/
    public Boolean lockFlag = false;

    /**
     * 是否回收站
     **/
    public Boolean isRecycleBin = false;


    /**
     * 栋座数量
     **/
    public Integer buildingNum;

    /**
     * 图片数量
     **/
    public Integer imgNum;

    /**
     * 房间数量
     **/
    public Integer houseNum;
    /**
     * 户型图数量
     **/
    public Integer houseTypeImgNum;
    /**
     * 楼盘数量
     **/
    public Integer estateNum;


    /**
     * 楼盘对应学校id
     **/
    public List<Integer> schoolIds;

    /**
     * 用电类型
     **/
    @Compare(value ="用电类型" )
    public String electricityType;

    /**
     * 用水类型
     **/
    @Compare(value ="用水类型" )
    public String waterType;

    /**
     * 地铁站点对应id
     **/
    public List<Integer> stationIds;


    /**
     * 学校信息集合
     **/
    public List<EstateSchoolPo> estateSchools;


    /**
     * 地铁站点信息集合
     **/
    public List<EstateStationPo> estateStations;

    /**
     * 行家楼盘 端口集合1:行家 2:端口
     **/
    public List<EstatePeerCompanyEstatePo> estatePeerCompanyEstates;

    /**
     * 住宅类型
     **/
    public Integer dwellingType;

    /**
     * 建筑结构
     **/
    @Compare(value = "建筑结构",enumName = "ArchitecturalStructure")
    public Integer architecturalStructure;


    /**
     * 是否同步cces
     **/
    public Boolean syncCCES = false;

    /**
     * 是否同步联动新盘
     **/
    public Boolean syncLianDong = false;

    /**
     * 是否同步房友圈
     **/
    public Boolean syncFangYouQuan = false;

    /**
     * 规划户数
     **/
    public Integer planHouseNumber;

    /**
     * 是否新盘(仅二手使用)
     **/
    public Boolean isNewEstate = false;

    /**
     * 代理开始时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date proxyBeginTime;

    /**
     * 代理结束时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date proxyEndTime;

    /**
     * 销售公司
     **/
    public String saleCompany;
    /**
     * 管理费（文本）
     **/
    @Compare(value = "管理费")
    public String propertyManagementFeeDesc;
    /**
     * 父楼盘ID
     **/
    @Compare("大盘")
    public Integer parentEstateID;

    /**
     * 父楼盘名称
     **/
    public String parentEstateName;
    /**
     * 父楼盘别名
     **/
    public String parentEstateAlias;
    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate = false;
    /**
     * 燃气类型
     **/
    @Compare(value ="燃气类型" ,enumName = "GasType")
    public String gasType;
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
     * 创建日期(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新日期(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    /**
     * 楼盘表附加工商写字楼信息
     **/
    public EstateUplinkInfoPo uplinkInfo;

    //扩展信息 EST_Estate_AdditionInfo

    /**
     * 腾讯街景
     **/
    public String pano;

    /**
     * 楼盘介绍
     **/
    @Compare("楼盘概况")
    public String estateDESC;

    /**
     * 周边配套
     **/
    @Compare("周边配套")
    public String aroundDESC;

    /**
     * 周边交通
     **/
    public String aroundTraffic;

    @Compare("备注")
    public String aroundFacilitie;

    /**
     * 楼盘特色
     **/
    @Compare("楼盘概况")
    public String estateFeature;

    /**
     * 规划配套
     **/
    public String planFacilitie;
    /**
     * 银行
     **/
    public String bankDesc;
    /**
     * 商店
     **/
    public String shoppingDesc;
    /**
     * 餐饮
     **/
    public String cateringDesc;
    /**
     * 地铁
     **/
    public String metroDesc;
    /**
     * 酒店
     **/
    public String hotelDesc;
    /**
     * 基础设施
     **/
    public String infrastructure;
    /**
     * 小区图锁定
     **/
    @Compare("小区图锁定")
    public Boolean isEstateImgLock = false;
    /**
     * 只租不售
     **/
    @Compare("只租不售")
    public Boolean isOnlyRent = false;
    /**
     * 官网名称
     **/
    @Compare("官网名称")
    public String estateWebName;
    /**
     * 操作来源  楼盘框架操作传下 EstateFrame
     **/
    public String operationSource;
    /**
     * 电梯数量
     **/
    @Compare("电梯数量")
    public String elevatorNumber;

    /**
     * 物业类型
     **/
    @Compare(value = "物业类型",enumName = "FloorHeightType")
    public Integer floorHeightType;

    /**
     * 房源类型
     **/
    @Compare(value = "房源类型",enumName = "DistrictType")
    public Integer districtType;
    /**
     * 归属部门
     */
    public String departmentName;
}
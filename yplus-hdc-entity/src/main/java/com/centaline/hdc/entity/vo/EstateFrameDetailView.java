package com.centaline.hdc.entity.vo;

import com.centaline.hdc.entity.constants.Compare;
import com.centaline.hdc.entity.po.estate.EstateAddressPo;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.estate.SimpleEstatePo;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
public class EstateFrameDetailView {


    private Integer estateID;

    private Integer parentEstateID;

    private Boolean lockFlag;

    /**
     * 楼盘别名
     */
    private String estateAlias;

    /**
     * 楼盘名称
     */
    private String estateName;


    /**
     * 竣工年代
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy" , timezone = "GMT+8")
    public Date completeYear ;

    /**
     * 楼盘地址
     */
    private String detailAddress;

    /**
     * 详细地址 20230807修改 上海存在多个地址
     * 编辑时需要传入 ID,estateid,addressid,Address
     * 新增时关联楼盘的地址需要传入 AddressID,Address
     **/
    public List<EstateAddressPo> detailAddressList;

    /**
     * 宗地号
     */
    public String landNumber;

    private Integer districtID;
    private Integer zoneID;
    private Integer gscopeID;
    private Integer cityID;
    private Integer webDistrictID;

    /**
     * 住宅战区
     **/
    public Integer businessDistrictID;

    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate;

    /**
     * 官网名称
     */
    private String webEstateName;


    /**
     * 楼盘产证名
     */
    private String certName ;

    private String districtName;

    /**
     * 板块名称
     **/
    public String gscopeName;

    public String businessDistrictName;

    /**
     * 地理片区名称
     **/
    public String zoneName;
    /**
     * 楼盘编码
     **/
    public String estateCode;

    /**
     * 大盘名称
     */
    private String communityName;



    /**
     * 指导均价
     */
    private BigDecimal avgPrice;

    /**
     * 房号规则
     */
    private Integer roomNoRule;

    /**
     * 行家对应楼盘
     */
    private String estateExpert;



    private List<EnumItemPo> propertyUsageObjects;
    private List<String> propertyUsages;

    private String sinaName;
    private String sofangName;
    private String anjukeName;

    private String isLock;
    private String isHouseTypeImgLock;
    private String isEstateImgLock;
    private String isOnlyRent;
    private String showInWeb;
    private String isLuxurious;
    private String cbx6;

    public List<Integer> subEstateIds;

    public List<SimpleEstatePo> subEstateInfo;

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

    private Integer floorHeightType;

    private List<portConfiguration> portConfigurationlist;

    /**
     * 房源类型
     **/
    private Integer districtType;

    private String districtTypeName;
    // 功能类型
    private String operationSource;

    /**
     * 楼盘类别 一手：2 二手：3
     **/
    public Byte marketLevel;

    /**
     * 经度
     **/
    public BigDecimal longitudes = BigDecimal.ZERO;


    /**
     * 纬度
     **/
    public BigDecimal latitudes = BigDecimal.ZERO;

    /**
     * 街道ID
     **/
    public Integer streetID;

    /**
     * 街道名称
     **/
    public String streetName;

    @Data
    public static class portConfiguration{
        private Integer id;
        private String value;
    }
}

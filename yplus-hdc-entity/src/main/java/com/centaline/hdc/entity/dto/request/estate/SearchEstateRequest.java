package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.constants.Compare;
import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.util.List;

/**
*楼盘所搜条件
**/
@Data
public class SearchEstateRequest extends BaseSearch {
    /**
     * 城市ID
     **/
    public Integer cityId;

    /**
     * 行政区Id
     **/
    public Integer districtID;
    /**
     * 住宅片区（片区）ID
     **/
    public Integer zoneID;

    /**
     * 板块ID
     **/
    public Integer gscopeID;
    /**
     * 写字楼战区
     **/
    public Integer officeDistrictID;

    /**
     * 写字楼片区
     **/
    public Integer officeZoneID;


    /**
     * 工商铺战区
     **/
    public Integer shopDistrictID;

    /**
     * 工商铺片区
     **/
    public Integer shopZoneID;
    /**
     * 线路id
     **/
    public Integer lineID;

    /**
     * 站点id
     **/
    public Integer stationID;
    /**
     * 学校id
     **/
    public Integer schoolID;

    /**
     * 是否户型图锁定
     **/
    public Boolean isHouseTypeImgLock;

    /**
     * 是否锁定
     **/
    public Boolean isLock;
    /**
     * 小区图锁定
     **/
    public Boolean isEstateImgLock;

    /**
     * 楼盘id集合
     **/
    public List<Integer> estateIDs;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 楼盘code集合
     **/
    public List<String> estateCodes;

    /**
     * 楼盘名称
     **/
    public String estateName;
    /**
     * 楼盘别名
     **/
    public String estateAlias;
    /**
     * 大盘楼盘名称
     **/
    public String bigEstateName;

    /**
     * 楼盘产证名
     **/
    public String certName;

    /**
     * 楼盘详细地址
     **/
    public String detailAddress;
    /**
     * 大盘详细地址
     **/
    public String detailAddressForBig;

    /**
     * 是否公共盘
     **/
    public Boolean isPublic;

    /**
     * 楼盘类别 一手：2 二手：3
     **/
    public Byte marketLevel;
    /**
     * 是否是大盘
     **/
    public Boolean isBigEstate = false;
    /**
     * 父盘ID
     **/
    public Integer parentEstateID;
    /**
     * 住宅战区（城区）ID
     **/
    public Integer businessDistrictID;
    /**
     * 物业用途
     **/
    public List<Integer> propertyUsages;

    private String departmentKeyId;

    /**
     * 是否是楼盘管理
     **/
    public Boolean isEstateManage = false;
    /**
     * 归属部门
     **/
    public String departmentName;

}
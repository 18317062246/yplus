package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*楼盘搜索条件
**/
@Data
public class EstateCriteria extends  BaseCriteria implements Serializable {
    /**
     * 城市ID
     **/
    public Integer cityId;

    /**
     * 行政区Id
     **/
    public Integer districtID;
    /**
     * 营业片区ID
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
     * 楼盘产证名
     **/
    public String certName;

    /**
     * 楼盘详细地址
     **/
    public String detailAddress;

    /**
     * 是否公共盘
     **/
    public Boolean isPublic;

    /**
     * 市场级别
     **/
    public Byte marketLevel;

    /**
     * 是否是大盘
     **/
    public Boolean isBigEstate;
    /**
     * 父盘ID
     **/
    public Integer parentEstateID;
    /**
     * 业务行政区ID
     **/
    public Integer businessDistrictID;

    private String departmentKeyId;
    /**
     * 物业用途
     **/
    public List<Integer> propertyUsages;

    /**
     * 是否主营楼盘
     **/
    public Boolean isMainEstate = false;

    /**
     * 【未出证】选项，是/否；默认值给“是”
     **/
    public Boolean isCertificate;

    public String orderBySQL=orderBySQL();

    @Override
    public String orderBySQL() {
        return " EstateName ASC";
    }
}

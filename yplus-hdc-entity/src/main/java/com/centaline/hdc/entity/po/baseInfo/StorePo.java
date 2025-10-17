package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import com.centaline.hdc.entity.po.estate.EstateStorePo;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
*门店实体
**/
@Data
public class StorePo<StoreStatusEnum> implements Serializable {
    /**
     * 门店id
     **/
    public Integer storeID;

    /**
     * 小区楼盘id
     **/
    public List<Integer> estateIds;

    /**
     * 主营小区列表
     **/
    public List<EstateStorePo> houseList;

    /**
     * 门店名称
     **/
    public String storeName;

    /**
     * 门店电话
     **/
    public String storeTEL;

    /**
     * 门店地址
     **/
    public String storeAddress;

    /**
     * 行政区id
     **/
    public Integer districtID;


    /**
     * 行政区名
     **/
    public String districtName;

    /**
     * 板块id
     **/
    public Integer gscopeID;

    /**
     * 板块名
     **/
    public String gscopeName;

    /**
     * 门店介绍
     **/
    public String storeInfo;

    /**
     * 门店荣誉
     **/
    public String storeHonor;

    /**
     * 经度
     **/
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     * 纬度
     **/
    public BigDecimal latitudes = BigDecimal.ZERO;

    /**
     * 门店图片地址
     **/
    public String storeImgPath;

    /**
     * 运营状态
     **/
    public StoreStatusEnum status;

    /**
     * 钥匙箱状态
     **/
    public Boolean centaBoxSwitch;

    /**
     * 创建时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 门店名称全拼
     **/
    public String storeNameFullPY;

    /**
     * 城市ID
     **/
    public Integer cityID;
}

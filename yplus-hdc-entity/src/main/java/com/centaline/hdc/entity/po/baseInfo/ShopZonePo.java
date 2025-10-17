package com.centaline.hdc.entity.po.baseInfo;

import com.centaline.hdc.entity.constants.JwtConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 工商铺片区实体 Table GEO_ShopZone
 *
 * @author wbluokang
 * */
@Data
public class ShopZonePo implements Serializable {
    /**
     * 工商铺片区ID
     */
    public Integer shopZoneID;

    /**
     * 工商铺片区名称
     */
    public String shopZoneName;

    /**
     * 片区名字全拼
     */
    public String fullPY;

    /**
     * 片区名字拼音首字母
     */
    public String firstPY;

    /**
     * 城市id
     */
    public Integer cityID;

    /**
     * 城市名称
     */
    public String cityName;

    /**
     * 工商铺战区id
     */
    public Integer shopDistrictID;

    /**
     * 工商铺战区名称
     */
    public String shopDistrictName;

    /**
     * 顺序
     */
    public Integer sequence;

    /**
     * 是否标记删除
     */
    public Boolean isDelete = false;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新用户工号
     */
    public String userNo;
    /**
     * 更新用户名
     */
    public String userName;
    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
}

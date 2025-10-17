package com.centaline.hdc.entity.po.baseInfo;

import com.centaline.hdc.entity.constants.JwtConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 写字楼片区实体 Table GEO_OfficeZone
 *
 * @author wbluokang
 *
 * */
@Data
public class OfficeZonePo implements Serializable {
    /**
     * 写字楼片区ID
     */
    public Integer officeZoneID;

    /**
     * 片区名称
     */
    public String officeZoneName;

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
     * 写字楼战区id
     */
    public Integer officeDistrictID;

    /**
     * 写字楼战区名称
     */
    public String officeDistrictName;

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

package com.centaline.hdc.entity.po.enumItem;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 枚举实体 CFG_EnumItem
 * */
@Data
public class EnumItemPo implements Serializable {
    /**
     * 枚举项ID
     * */
    public Integer itemID;

    /**
     * 枚举id
     * */
    public Integer enumID;

    /**
     * 枚举项名
     * */
    public String itemName;

    public String itemNo;

    /**
     * 枚举正则匹配
     * */
    public String itemValue;

    /**
     * 顺序
     * */
    public Integer sequence;

    /**
     * 用户工号
     * */
    public String userNo;

    /**
     * 用户名
     * */
    public String userName;

    /**
     * 是否标记删除
     * */
    public Boolean isDelete = false;

    /**
     * 创建时间
     * */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间
     * */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 枚举英文名
     * */
    public String enumName;

    /**
     * 枚举名
     * */
    public String enumDescription;

    /**
     * 是否官网显示
     * */
    public Boolean isShow;
}

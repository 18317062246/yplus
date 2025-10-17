package com.centaline.hdc.entity.po.estate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
*楼盘图片实体
**/
@Data
public class EstateImgPo implements Serializable {
    /**
     * 楼盘图片id
     **/
    public Long estateImgID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 栋座ID
     **/
    public Long buildingID;

    /**
     * 栋座名称
     **/
    public String buildingName;

    /**
     * 图片路径
     **/
    public String imgPath;

    /**
     * 图片类型
     **/
    public Integer imgType;

    /**
     * 图片子类型
     **/
    public Integer imgSubType;

    /**
     * 图片标题
     **/
    public String imgTitle;

    /**
     * 图片描述
     **/
    public String imgDesc;

    /**
     * 是否默认图
     **/
    public Boolean isDefault = false;

    /**
     * 图片顺序
     **/
    public Integer sequence;

    /**
     * 是否标记删除
     **/
    public Boolean isDelete = false;

    /**
     * 创建时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;
}

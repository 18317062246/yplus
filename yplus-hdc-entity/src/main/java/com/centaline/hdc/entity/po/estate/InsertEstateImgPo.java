package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *批量添加楼盘图片
 **/
@Data
public class InsertEstateImgPo implements Serializable {

    /**
     *楼盘ID
     **/
    public Integer estateID;
    /**
     *用户编号
     **/
    public String userNo;

    /**
     *用户名称
     **/
    public String userName;
    /**
     *图片类型
     **/
    public Integer imageType;

    /// <summary>
    /// 楼盘图片集合
    /// </summary>
    /**
     *楼盘图片集合
     **/
    public List<EstateImgPo> estateImgs;
}

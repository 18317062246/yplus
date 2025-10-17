package com.centaline.hdc.entity.po.estate;

import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *替换现有户型图
 **/
@Data
public class InsertHouseTypeImgPo implements Serializable {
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
     *楼盘图片集合
     **/
    public List<HouseTypeImgPo> houseTypeImgs;
}

package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;

/**
 *门店对应楼盘实体
 **/
@Data
public class EstateStorePo implements Serializable {

    /**
     * 门店id
     **/
    public int storeID;

    /**
     * 楼盘id
     **/
    public int estateID;

    /**
     * 楼盘名
     **/
    public String estateName;

}

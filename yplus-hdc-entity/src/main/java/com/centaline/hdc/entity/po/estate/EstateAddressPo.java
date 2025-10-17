package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;

/**
 * 楼盘文书
 **/
@Data
public class EstateAddressPo implements Serializable {
    /**
     * addressID
     **/
    public  Integer ID;
    /**
     * addressID
     **/
    public  Integer addressID;
    /**
     * estateID
     **/
    public  Integer estateID;
    /**
     * 地址
     **/
    public  String address;
}

package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *导入楼盘清洗数据
 **/
@Data
public class ImportEstatePo implements Serializable {
    /**
     *estateCode
     **/
    public String estateCode;
    /**
     *estateName
     **/
    public String estateName;
    /**
     *buildingName
     **/
    public String buildingName;
    /**
     *houseNo
     **/
    public String houseNo;
    /**
     *floor
     **/
    public String floor;
    /**
     *floorAll
     **/
    public String floorAll;
    /**
     *square
     **/
    public String square;
    /**
     *insideSquare
     **/
    public String insideSquare;
    public String isNewHouse;
}

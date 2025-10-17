package com.centaline.hdc.entity.dto.response.clean;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
*导入楼盘数据错误数据Dto定义
**/
@Data
public class ImportEstateErrorData implements Serializable {
    /**
     * Excel对应行号
     **/
    public Integer lineNo;

    /**
     * 楼盘编号（导入的）
     **/
    public String estateCode;

    /**
     * 楼盘名称（导入的）
     **/
    public String estateName;

    /**
     * 栋座名称（导入的）
     **/
    public String buildingName;

    /**
     * 房号（导入的）
     **/
    public String houseNo;

    /**
     * 楼层（导入的）
     **/
    public String floor;

    /**
     * 总楼层（导入的）
     **/
    public String floorAll;

    /**
     * 面积（导入的）
     **/
    public String square;

    /**
     * 套内面积（导入的）
     **/
    public String insideSquare;

    /**
     * 导入楼盘数据错误类型
     **/
    public String importEstateErrorType;
}
package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/15 13:27
 */
@Data
public class RecycleBinCriteria extends BaseCriteria implements Serializable {
    /**
     * 住宅战区
     **/
    public Integer businessDistrictId;

    /**
     * 片区id
     **/
    public Integer zoneId;

    /**
     * 楼盘名称
     **/
    public String estateNameMatch;

    /**
     * 栋座单元
     **/
    public String buildingNameMatch;

    /**
     * 房间号
     **/
    public String roomNoMatch;

    /**
     * 市场级别
     **/
    public Byte marketLevel;

    /**
     * A+对应id
     **/
    public String aplusId;

    public Integer buildingID;

    public String buildingName;

    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " UpdateTime DESC ";
    }


    public Integer offset;


    public Integer limit;

}
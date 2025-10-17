package com.centaline.hdc.entity.po.building;

import com.centaline.hdc.entity.po.school.SchoolPo;
import lombok.Data;

import java.io.Serializable;

/**
 *栋座实体
 **/
@Data
public class BuildingSchoolPo  extends SchoolPo implements Serializable {
    /**
     * 楼盘ID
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
}
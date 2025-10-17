package com.centaline.hdc.entity.po.estate;

import com.centaline.hdc.entity.po.school.SchoolPo;
import lombok.Data;

import java.io.Serializable;

/**
*学校对应楼盘实体
**/
@Data
public class EstateSchoolPo extends SchoolPo implements Serializable {

    /**
     * 楼盘ID
     **/
    public Integer estateID;
    /**
     * 楼盘ID
     **/
    public String estateName;
}
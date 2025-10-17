package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*枚举搜索
**/
@Data
public class EnumCriteria implements Serializable {

    /**
     * 是否在官网显示
     **/
    public Boolean isShow;
    public String enumName;
    public Integer enumID;
    public List<Integer> enumIdList;
    public String orderBySQL = "EnumID ASC";
}
package com.centaline.hdc.entity.po.criteria;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*清洗工具对比结果查询条件
**/
@Data
public class CleanDataDifferentResultCriteria   extends BaseSearch implements Serializable {
    /**
     * 房源编码
     **/
    public String estateCode;

    /**
     * 差异类型 0全部 ,1多余,2缺少
     **/
    public Integer differentType;

    /**
     * 对比类型  0房号 1栋座
     **/
    public Integer contrastType;

    /**
     * 排序
     **/
    public String orderBySQL = "UpdateTime DESC";
}
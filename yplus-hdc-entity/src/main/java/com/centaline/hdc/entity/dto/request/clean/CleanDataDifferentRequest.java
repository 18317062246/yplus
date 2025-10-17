package com.centaline.hdc.entity.dto.request.clean;

import com.centaline.hdc.entity.po.criteria.BaseCriteria;
import lombok.Data;

import java.io.Serializable;

/**
*查找对比结果
**/
@Data
public class CleanDataDifferentRequest extends BaseCriteria implements Serializable {
    /**
    *房源编码
    **/
    public String estateCode ;

    /**
    *差异类型 0全部 ,1多余,2缺少
    **/
    public Integer differentType ;

    /**
    *对比类型  0房号 1栋座
    **/
    public Integer contrastType ;

    @Override
    public String orderBySQL() {
        return null;
    }
}


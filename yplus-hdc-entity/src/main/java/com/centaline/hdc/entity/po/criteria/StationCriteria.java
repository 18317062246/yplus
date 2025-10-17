package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/8 11:34
 */
@Data
public class StationCriteria extends BaseCriteria implements Serializable {
    /**
     *地铁线ID
     **/
    public Integer lineId;

    /**
     *城市ID
     **/
    public Integer cityId;

    /**
     * 排序
     **/
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}

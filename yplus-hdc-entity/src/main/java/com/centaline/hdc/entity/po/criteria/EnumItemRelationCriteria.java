package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * 枚举项关联搜索
 * */
@Data
public class EnumItemRelationCriteria extends BaseCriteria implements Serializable {

    /**
     * 枚举项id
     * */
    public Integer enumItemId;

    @Override
    public String orderBySQL() {
        return "Sequence ASC";
    }
}

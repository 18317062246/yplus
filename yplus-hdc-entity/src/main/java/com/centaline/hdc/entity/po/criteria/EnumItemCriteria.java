package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

@Data
public class EnumItemCriteria extends BaseCriteria implements Serializable {
    /**
     * 枚举id
     */
    public Integer enumId;

    /**
     * 枚举英文名
     */
    public String enumName;

    /**
     * 枚举名
     */
    public String enumDescription;
    /**
     * 枚举项id
     */
    public Integer enumItemId;
    /**
     * 是否官网显示
     */
    public Boolean isShow;
    /**
     * 排序
     */
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return "Sequence ASC,UpdateTime DESC";
    }
}
package com.centaline.hdc.entity.dto.request.enumItem;

import lombok.Data;

import java.io.Serializable;

/**
 * 枚举项关联搜索
 * */
@Data
public class SearchEnumItemRelationByCriteriaRequest implements Serializable {
    /**
     * 枚举项id
     * */
    public Integer enumItemId;
}

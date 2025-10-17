package com.centaline.hdc.entity.po.enumItem;

import lombok.Data;

import java.io.Serializable;

/**
 * 枚举项关联枚举项
 * */
@Data
public class EnumItemRelationPo implements Serializable {
    /**
     * 枚举项id
     * */
    public Integer itemID;

    /**
     * 关联的枚举项id
     * */
    public Integer relationItemID;
}

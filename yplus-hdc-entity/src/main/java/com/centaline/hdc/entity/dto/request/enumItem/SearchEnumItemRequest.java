package com.centaline.hdc.entity.dto.request.enumItem;

import lombok.Data;

import java.io.Serializable;

/**
 * 搜索枚举项
 * */
@Data
public class SearchEnumItemRequest implements Serializable {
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
}

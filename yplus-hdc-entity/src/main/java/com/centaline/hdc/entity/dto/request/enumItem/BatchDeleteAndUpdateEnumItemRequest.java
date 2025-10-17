package com.centaline.hdc.entity.dto.request.enumItem;

import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 根据枚举项id列表批量删除和更新枚举项
 * */
@Data
public class BatchDeleteAndUpdateEnumItemRequest implements Serializable {
    /**
    *枚举id
    **/
    public Integer enumID;
    /**
    *需要删除的枚举项id列表
    **/
    public List<Integer> itemIdList;
    /**
    *需要更新的枚举项列表
    **/
    public List<EnumItemPo> enumItemList;
}
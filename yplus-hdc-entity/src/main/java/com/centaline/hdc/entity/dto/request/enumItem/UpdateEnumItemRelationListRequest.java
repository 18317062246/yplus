package com.centaline.hdc.entity.dto.request.enumItem;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 搜索枚举项
 * */
@Data
public class UpdateEnumItemRelationListRequest implements Serializable {

    /**
     * 枚举项id
     */
    public Integer id;

    /**
     * 关联项id列表
     */
    public List<Integer> relationIdList;
}

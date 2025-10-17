package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.enumItem.*;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemRelationPo;

import java.util.List;

/**
 * 枚举项
 * */
public interface IEnumItemDubboService {
    /**
     * 批量添加枚举项
     */
    DataResult<Boolean> batchAddEnumItem(BatchAddEnumItemRequest request);

    /**
     * 批量修改、删除枚举项
     */
    DataResult<Boolean> batchDeleteAndUpdateEnumItem(BatchDeleteAndUpdateEnumItemRequest request);

    /**
     * 枚举项搜索
     */
    DataResult<List<EnumItemPo>> searchEnumItem(SearchEnumItemRequest request);

    /**
     * 检查枚举项名字是否存在
     */
    DataResult<Boolean> checkEnumItemName(CheckEnumItemNameRequest request);

    /**
     * 枚举项关联关系搜索
     */
    DataResult<List<EnumItemRelationPo>> searchEnumItemRelationByCriteria(SearchEnumItemRelationByCriteriaRequest request);

    /**
     * 枚举项关联关系修改
     */
    DataResult<Integer> updateEnumItemRelationList(UpdateEnumItemRelationListRequest request);

    /*
     * @Author huzq
     * @Description  根据ItemId搜索下级枚举项
     * @Date 11:17 2022/9/16
     * @Param [request]
     * @return com.centaline.hdc.entity.dto.DataResult<java.util.List<com.centaline.hdc.entity.po.enumItem.EnumItemPo>>
     **/
    public DataResult<List<EnumItemPo>> searchRelationByItemID(SearchEnumItemRequest request);
}

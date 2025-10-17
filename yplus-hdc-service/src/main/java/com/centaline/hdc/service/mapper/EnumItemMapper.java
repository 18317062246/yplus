package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.criteria.EnumItemCriteria;
import com.centaline.hdc.entity.po.criteria.EnumItemRelationCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.centaline.hdc.entity.po.enumItem.ORMEnumItemIDPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 枚举
 * */
@Repository
public interface EnumItemMapper {


    /**
     * 批量删除
     */
    Integer batchDelete(@Param("list") List<Integer> deleteIds);

    /**
     * 搜索枚举项
     */
    List<EnumItemPo> searchByCriteria(EnumItemCriteria criteria);

    /**
     * 根据枚举id、枚举项名查找枚举项总数
     */
    Integer getByEumItemAndEnum(@Param("enumId") Integer enumId, @Param("enumItemId") Integer enumItemId, @Param("enumItemName") String enumItemName);

    /***
     * 批量检查重复
     * */
    List<String> batchGetByNameAndEnum(@Param("enumId") Integer enumId, @Param("itemNames") List<String> itemNames);

    /**
     * 枚举项关联搜索
     */
    List<EnumItemRelationPo> searchEnumItemRelationByCriteria(EnumItemRelationCriteria criteria);

    /**
     * 枚举项关联关系修改
     */
    Integer updateEnumItemRelationList(@Param("id") Integer id, @Param("reliationIdList") List<Integer> relationIdList);

    /**
     * 更新
     */
    Integer updateById(EnumItemPo item);

    /**
     * 更新
     */
    Integer insert(EnumItemPo item);

    /**
     * 删除
     */
    Integer markForDelete(Integer id);

    /**
     * 获取单个
     */
    EnumItemPo getById(Integer id);

    /**
     * 获取多个
     */
    List<EnumItemPo> getByIds(@Param("enumItemIds") List<Integer> ids);

    /***
     * 批量检查重复
     * */
    List<EnumItemPo> batchGetByName(@Param("itemNames") List<String> itemNames);

    /**
     * 根据ItemId搜索下级枚举项
     */
    List<EnumItemPo> searchRelationByItemID(EnumItemCriteria criteria);

    /**
     * APlusItemID 获取 Itemid
     */
    ORMEnumItemIDPo getOrmEnumItemId(String aplusItemId);
}
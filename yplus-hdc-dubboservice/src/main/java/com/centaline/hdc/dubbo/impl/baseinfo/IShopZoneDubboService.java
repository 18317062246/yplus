package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.shopZone.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;

import java.util.List;

/**
 * 工商铺片区
 * @author wbluokang
 */
public interface IShopZoneDubboService {

    /**
     * 添加工商铺片区
     */
    DataResult<Integer> addShopZone(AddOrUpdateShopZoneRequest request);

    /**
     * 更新工商铺片区
     */
    DataResult<Integer> updateShopZone(AddOrUpdateShopZoneRequest request);

    /**
     * 根据工商铺片区id删除工商铺片区信息
     */
    DataResult<Integer> deleteShopZone(DeleteShopZoneRequest request);

    /**
     * 检查工商铺片区名字是否存在
     */
    DataResult<Boolean> checkShopZoneName(CheckShopZoneNameRequest request);

    /**
     * 搜索工商铺片区
     */
    DataResult<List<ShopZonePo>> searchShopZone(SearchShopZoneRequest request);
    /**
     * 搜索工商铺片区分页
     */
    DataResult<PageInfo<ShopZonePo>> searchShopZonePage(SearchShopZoneRequest request);

    /**
     * 查询工商铺片区信息
     */
    DataResult<ShopZonePo> getShopZoneById(GetShopZoneByIdRequest request);
}
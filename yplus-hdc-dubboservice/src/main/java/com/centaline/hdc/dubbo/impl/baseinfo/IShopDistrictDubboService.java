package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.shopDistrict.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.ShopDistrictPo;

import java.util.List;

/**
 * 工商铺战区
 *
 * @author wbluokang
 * */
public interface IShopDistrictDubboService {
    /**
     * 添加工商铺战区
     */
    DataResult<Boolean> addShopDistrict(AddOrUpdateShopDistrictRequest request);

    /**
     * 更新工商铺战区
     */
    DataResult<Boolean> updateShopDistrict(AddOrUpdateShopDistrictRequest request);

    /**
     * 根据id更新工商铺战区
     */
    DataResult<Boolean> deleteShopDistrict(DeleteShopDistrictRequest request);

    /**
     * 检查工商铺战区名字是否存在
     */
    DataResult<Boolean> checkShopDistrictName(CheckShopDistrictNameRequest request);

    /**
     * 获取所有工商铺战区
     */
    DataResult<List<ShopDistrictPo>> getAllShopDistrict(GetAllShopDistrictRequest request);

    /**
     * 根据id查询工商铺战区
     */
    DataResult<ShopDistrictPo> getShopDistrictById(GetShopDistrictByIdRequest request);

    /**
     * 搜索所有工商铺战区
     */
    DataResult<PageInfo<ShopDistrictPo>> searchByCriteriaForPage(SearchShopDistrictRequest request);
}
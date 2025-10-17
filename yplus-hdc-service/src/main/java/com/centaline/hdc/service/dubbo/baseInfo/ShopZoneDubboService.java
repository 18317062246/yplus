package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.shopZone.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IShopZoneDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;
import com.centaline.hdc.service.service.baseInfo.ShopZoneService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
@DubboService(interfaceClass = IShopZoneDubboService.class)
public class ShopZoneDubboService implements IShopZoneDubboService {
    @Resource
    private ShopZoneService shopZoneService;

    /**
     * 添加工商铺片区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-region.edit")
    public DataResult<Integer> addShopZone(AddOrUpdateShopZoneRequest request) {
        return DataResult.Success(shopZoneService.addShopZone(request));
    }

    /**
     * 更新工商铺片区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-region.edit")
    public DataResult<Integer> updateShopZone(AddOrUpdateShopZoneRequest request) {
        return DataResult.Success(shopZoneService.updateShopZone(request));
    }

    /**
     * 根据工商铺片区id删除工商铺片区信息
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-region.edit")
    public DataResult<Integer> deleteShopZone(DeleteShopZoneRequest request) {
        return DataResult.Success(shopZoneService.deleteShopZone(request));
    }

    /**
     * 检查工商铺片区名字是否存在
     *
     * @param request
     */
    @Override
    public DataResult<Boolean> checkShopZoneName(CheckShopZoneNameRequest request) {
        return DataResult.Success(shopZoneService.checkShopZoneName(request));
    }

    /**
     * 搜索工商铺片区
     *
     * @param request
     */
    @Override
    public DataResult<List<ShopZonePo>> searchShopZone(SearchShopZoneRequest request) {
        return DataResult.Success(shopZoneService.searchShopZone(request));
    }

    /**
     * 搜索工商铺片区分页
     * @param request
     * @return
     */
    @Override
    public DataResult<PageInfo<ShopZonePo>> searchShopZonePage(SearchShopZoneRequest request) {
        return DataResult.Success(shopZoneService.searchShopZonePage(request));
    }

    /**
     * 查询工商铺片区信息
     *
     * @param request
     */
    @Override
    public DataResult<ShopZonePo> getShopZoneById(GetShopZoneByIdRequest request) {
        return DataResult.Success(shopZoneService.getShopZoneById(request));
    }
}

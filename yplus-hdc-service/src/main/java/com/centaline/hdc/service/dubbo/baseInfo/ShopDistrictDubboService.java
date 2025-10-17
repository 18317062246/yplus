package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.shopDistrict.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IShopDistrictDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.ShopDistrictPo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.ShopDistrictService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
@DubboService(interfaceClass = IShopDistrictDubboService.class)
public class ShopDistrictDubboService implements IShopDistrictDubboService {

    @Resource
    private ShopDistrictService shopDistrictService;

    /**
     * 添加工商铺战区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-district.edit")
    public DataResult<Boolean> addShopDistrict(AddOrUpdateShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.addShopDistrict(request));
    }

    /**
     * 更新工商铺战区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-district.edit")
    public DataResult<Boolean> updateShopDistrict(AddOrUpdateShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.updateShopDistrict(request));
    }

    /**
     * 根据id更新工商铺战区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-district.edit")
    public DataResult<Boolean> deleteShopDistrict(DeleteShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.deleteShopDistrict(request));
    }

    /**
     * 检查工商铺战区名字是否存在
     *
     * @param request
     */
    @Override
    public DataResult<Boolean> checkShopDistrictName(CheckShopDistrictNameRequest request) {
        return DataResult.Success(shopDistrictService.checkShopDistrictName(request));
    }

    /**
     * 获取所有工商铺战区
     *
     * @param request
     */
    @Override
    public DataResult<List<ShopDistrictPo>> getAllShopDistrict(GetAllShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.getAllShopDistrict(request));
    }

    /**
     * 根据id查询工商铺战区
     *
     * @param request
     */
    @Override
    public DataResult<ShopDistrictPo> getShopDistrictById(GetShopDistrictByIdRequest request) {
        return DataResult.Success(shopDistrictService.getShopDistrictById(request));
    }

    /**
     * 搜索所有工商铺战区
     *
     * @param request
     */
    @Override
    public DataResult<PageInfo<ShopDistrictPo>> searchByCriteriaForPage(SearchShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.searchShopDistrict(request));
    }
}

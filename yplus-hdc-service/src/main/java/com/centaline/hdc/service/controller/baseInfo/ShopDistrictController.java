package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.shopDistrict.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.ShopDistrictPo;
import com.centaline.hdc.service.service.baseInfo.ShopDistrictService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 商铺战区
 * */
@Slf4j
@Controller
@RequestMapping("shopDistrict")
@Api(tags = "商铺战区")
public class ShopDistrictController {

    @Autowired
    private ShopDistrictService shopDistrictService;

    @ApiOperation(value = "添加商铺战区")
    @PostMapping("addShopDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-district.edit")
    public DataResult<Boolean> addShopDistrict(@RequestBody AddOrUpdateShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.addShopDistrict(request));
    }

    @ApiOperation(value = "更新商铺战区")
    @PostMapping("updateShopDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-district.edit")
    public DataResult<Boolean> updateShopDistrict(@RequestBody AddOrUpdateShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.updateShopDistrict(request));
    }

    @ApiOperation(value = "根据id更新商铺战区")
    @PostMapping("deleteShopDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-district.edit")
    public DataResult<Boolean> deleteShopDistrict(@RequestBody DeleteShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.deleteShopDistrict(request));
    }


    @ApiOperation(value = "检查商铺战区名字是否存在")
    @PostMapping("checkShopDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkShopDistrictName(@RequestBody CheckShopDistrictNameRequest request) {
        return DataResult.Success(shopDistrictService.checkShopDistrictName(request));
    }

    @ApiOperation(value = "获取所有商铺战区")
    @PostMapping("getAllShopDistrict")
    @ResponseBody
    public DataResult<List<ShopDistrictPo>> getAllShopDistrict(@RequestBody GetAllShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.getAllShopDistrict(request));
    }

    @ApiOperation(value = "搜索所有商铺战区")
    @PostMapping("searchShopDistrict")
    @ResponseBody
    public DataResult<PageInfo<ShopDistrictPo>> searchShopDistrict(@RequestBody SearchShopDistrictRequest request) {
        return DataResult.Success(shopDistrictService.searchShopDistrict(request));
    }

    @ApiOperation(value = "根据id查询商铺战区")
    @PostMapping("getShopDistrictById")
    @ResponseBody
    public DataResult<ShopDistrictPo> getShopDistrictById(@RequestBody GetShopDistrictByIdRequest request) {
        return DataResult.Success(shopDistrictService.getShopDistrictById(request));
    }
}
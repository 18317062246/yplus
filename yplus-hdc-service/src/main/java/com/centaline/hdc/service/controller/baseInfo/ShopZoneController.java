package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.shopZone.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;
import com.centaline.hdc.service.service.baseInfo.ShopZoneService;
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
 * 工商铺片区
 * */
@Slf4j
@Controller
@RequestMapping("shopZone")
@Api(tags = "商铺片区")
public class ShopZoneController {

    @Autowired
    private ShopZoneService shopZoneService;

    @ApiOperation(value = "添加商铺片区")
    @PostMapping("addShopZone")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-region.edit")
    public DataResult<Integer> addShopZone(@RequestBody AddOrUpdateShopZoneRequest request) {
        return DataResult.Success(shopZoneService.addShopZone(request));
    }

    @ApiOperation(value = "更新商铺片区")
    @PostMapping("updateShopZone")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-region.edit")
    public DataResult<Integer> updateShopZone(@RequestBody AddOrUpdateShopZoneRequest request) {
        return DataResult.Success(shopZoneService.updateShopZone(request));
    }

    @ApiOperation(value = "根据商铺片区id删除商铺片区信息")
    @PostMapping("deleteShopZone")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.shop-region.edit")
    public DataResult<Integer> deleteShopZone(@RequestBody DeleteShopZoneRequest request) {
        return DataResult.Success(shopZoneService.deleteShopZone(request));
    }


    @ApiOperation(value = "检查商铺片区名字是否存在")
    @PostMapping("checkShopZoneName")
    @ResponseBody
    public DataResult<Boolean> checkShopZoneName(@RequestBody CheckShopZoneNameRequest request) {
        return DataResult.Success(shopZoneService.checkShopZoneName(request));
    }

    @ApiOperation(value = "搜索商铺片区")
    @PostMapping("searchShopZone")
    @ResponseBody
    public DataResult<List<ShopZonePo>> searchShopZone(@RequestBody SearchShopZoneRequest request) {
        return DataResult.Success(shopZoneService.searchShopZone(request));
    }

    @ApiOperation(value = "搜索商铺片区")
    @PostMapping("searchShopZonePage")
    @ResponseBody
    public DataResult<PageInfo<ShopZonePo>> searchShopZonePage(@RequestBody SearchShopZoneRequest request) {
        return DataResult.Success(shopZoneService.searchShopZonePage(request));
    }

    @ApiOperation(value = "根据城市id和片区id查询商铺片区信息")
    @PostMapping("getShopZoneById")
    @ResponseBody
    public DataResult<ShopZonePo> getShopZoneById(@RequestBody GetShopZoneByIdRequest request) {
        return DataResult.Success(shopZoneService.getShopZoneById(request));
    }
}
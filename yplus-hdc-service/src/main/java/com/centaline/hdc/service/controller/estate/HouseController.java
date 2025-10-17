package com.centaline.hdc.service.controller.estate;

import com.centaline.hdc.entity.dto.request.house.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.house.ORMHouseIDPo;
import com.centaline.hdc.service.service.estate.HouseService;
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
 * 房间服务
 * */
@Slf4j
@Controller
@RequestMapping("house")
@Api(tags="房间")
public class HouseController {
    @Autowired
    private HouseService houseService;

    /**
     * 房间列表分页查询
     */
    @ApiOperation(value = "房间列表分页查询")
    @PostMapping("searchHouse")
    @ResponseBody
    public DataResult<PageInfo<HousePo>> searchHouse(@RequestBody SearchHouseRequest request) {
        return DataResult.Success(houseService.searchHouse(request));
    }

    /**
     * 房间列表集合
     */
    @ApiOperation(value = "房间列表集合")
    @PostMapping("searchHouseList")
    @ResponseBody
    public DataResult<List<HousePo>> searchHouseList(@RequestBody SearchHouseListRequest request) {

        return DataResult.Success(houseService.searchHouseList(request));
    }

    /**
     * 批量添加房间
     */
    @ApiOperation(value = "批量添加房间")
    @PostMapping("batchGenerateHouse")
    @ResponseBody
    public DataResult<Boolean> batchGenerateHouse(@RequestBody BatchGenerateHouseRequest request) {

        return DataResult.Success(houseService.batchGenerateHouse(request));
    }

    /**
     * 编辑房间
     */
    @ApiOperation(value = "编辑房间")
    @PostMapping("editHouse")
    @ResponseBody
    public DataResult<Boolean> editHouse(@RequestBody EditHouseRequest request) {
        return DataResult.Success(houseService.editHouse(request));
    }

    /**
     * 添加房间
     */
    @ApiOperation(value = "添加房间")
    @PostMapping("addHouse")
    @ResponseBody
    public DataResult<Boolean> addHouse(@RequestBody AddHouseRequest request) {
        return DataResult.Success(houseService.addHouse(request));
    }

    /**
     * 根据房间id 获取房间信息
     */
    @ApiOperation(value = "根据房间id 获取房间信息")
    @PostMapping("getHouseById")
    @ResponseBody
    public DataResult<HousePo> getHouseById(@RequestBody GetHouseByIdRequest request) {
        return DataResult.Success(houseService.getHouseById(request));
    }

    /**
     * 删除房间
     */
    @ApiOperation(value = "删除房间")
    @PostMapping("deleteHouse")
    @ResponseBody
    public DataResult<Boolean> deleteHouse(@RequestBody DeleteHouseRequest request) {
        return DataResult.Success(houseService.deleteHouse(request));
    }

    /**
     * 批量转移房间
     */
    @ApiOperation(value = "批量转移房间")
    @PostMapping("batchTransferHouse")
    @ResponseBody
    public DataResult<Boolean> batchTransferHouse(@RequestBody BatchTransferHouseRequest request) {
        return DataResult.Success(houseService.batchTransferHouse(request));
    }

    /**
     * 合并房间
     */
    @ApiOperation(value = "合并房间")
    @PostMapping("mergeHouse")
    @ResponseBody
    public DataResult<Boolean> mergeHouse(@RequestBody MergeHouseRequest request) {
        return DataResult.Success(houseService.mergeHouse(request));
    }

//    /**
//     * 获取房间对应房源归属人信息
//     */
//    @ApiOperation(value = "获取房间对应房源归属人信息")
//    @PostMapping("housePropertyChief")
//    @ResponseBody
//    public DataResult<List<HousePropertyChiefPo>> housePropertyChief(@RequestBody HousePropertyChiefRequest request) {
//        return DataResult.Success(houseService.housePropertyChief(request));
//    }

    @ApiOperation(value = "根据房间号，获取对应A+关联号")
    @PostMapping("getAPlusHouseMapping")
    @ResponseBody
    public DataResult<List<ORMHouseIDPo>> getAPlusHouseMapping(@RequestBody GetAPlusHouseMappingRequest request) {
        return DataResult.Success(houseService.getAPlusHouseMapping(request));
    }

    /**
     * 根据房间id集合设置房间锁定/解锁
     */
    @ApiOperation(value = "根据房间id集合设置房间锁定/解锁")
    @PostMapping("batchSetLockHouse")
    @ResponseBody
    public DataResult<Boolean> batchSetLockHouse(@RequestBody BatchSetLockHouseRequest request) {
        return DataResult.Success(houseService.batchSetLockHouse(request));
    }

    /**
     * 根设置户型图关联
     */
    @ApiOperation(value = "根设置户型图关联")
    @PostMapping("setHouseTypeImgLink")
    @ResponseBody
    public DataResult<Boolean> setHouseTypeImgLink(@RequestBody SetHouseTypeImgLinkRequest request) {
        return DataResult.Success(houseService.setHouseTypeImgLink(request));
    }

    /**
     * 取消户型图关联
     */
    @ApiOperation(value = "取消户型图关联")
    @PostMapping("cancelHouseTypeImgLink")
    @ResponseBody
    public DataResult<Boolean> cancelHouseTypeImgLink(@RequestBody CancelHouseTypeImgLinkRequest request) {
        return DataResult.Success(houseService.cancelHouseTypeImgLink(request));
    }


    /**
     * 根据房间id 获取关联户型图信息
     */
    @ApiOperation(value = " 根据房间id 获取关联户型图信息")
    @PostMapping("getHouseTypeImgById")
    @ResponseBody
    public DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(@RequestBody GetHouseTypeImgByIdRequest request) {
        return DataResult.Success(houseService.getHouseTypeImgById(request));
    }

    /**
     * 批量修改房间信息
     */
    @ApiOperation(value = "批量修改房间信息")
    @PostMapping("batchUpdateHouse")
    @ResponseBody
    public DataResult<Boolean> batchUpdateHouse(@RequestBody BatchUpdateHouseRequest request) {
        return DataResult.Success(houseService.batchUpdateHouse(request));
    }

    /**
     * 批量设置一手房
     */
    @ApiOperation(value = "批量设置一手房")
    @PostMapping("batchSetIsNewHouse")
    @ResponseBody
    public DataResult<Boolean> batchSetIsNewHouse(@RequestBody BatchSetIsNewHouseRequest request) {
        return DataResult.Success(houseService.batchSetIsNewHouse(request));
    }

    /**
     * 根据栋座id获取单元名
     */
    @ApiOperation(value = "根据栋座id获取单元名")
    @PostMapping("getUnitNamesByBuildingId")
    @ResponseBody
    public DataResult<List<String>> getUnitNamesByBuildingId(@RequestBody GetUnitNamesByBuildingIdRequest request) {
        return DataResult.Success(houseService.getUnitNamesByBuildingId(request));
    }
}
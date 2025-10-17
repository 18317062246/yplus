package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.district.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.DistrictService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 行政区
 * */
@Slf4j
@Controller
@RequestMapping("district")
@Api(tags  = "行政区")
public class DistrictController {

    @Autowired
    private DistrictService districtService;

    @ApiOperation(value = "根据行政区ID查找行政区")
    @PostMapping("gtDistrictById")
    @ResponseBody
    public DataResult<DistrictPo> gtDistrictById(@RequestBody GetDistrictByIdRequest request) {
        return DataResult.Success(districtService.getDistrictById(request));
    }

    @ApiOperation(value = "添加行政区")
    @PostMapping("addDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district-type.edit")
    public DataResult<Integer> addDistrict(@RequestBody AddDistrictRequest request) {
        return DataResult.Success(districtService.addDistrict(request));
    }

    @ApiOperation(value = "根据ID更新行政区信息")
    @PostMapping("updateDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district-type.edit")
    public DataResult<Integer> updateDistrict(@RequestBody UpdateDistrictRequest request) {
        return DataResult.Success(districtService.updateDistrict(request));
    }

    @ApiOperation(value = "行政区搜索")
    @PostMapping("searchDistrict")
    @ResponseBody
    public DataResult<PageInfo<DistrictPo>> searchDistrict(@RequestBody SearchDistrictRequest request) {
        return DataResult.Success(districtService.searchDistrict(request));
    }
    @ApiOperation(value = "获取行政区")
    @PostMapping("getAllDistrict")
    @ResponseBody
    public DataResult<List<DistrictPo>> getAllDistrict(@RequestBody GetAllDistrictRequest request) {
        return DataResult.Success(districtService.getAllDistrict(request));
    }

    @ApiOperation(value = "根据行政区ID删除行政区")
    @PostMapping("deleteDistrictById")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district-type.edit")
    public DataResult<Integer> deleteDistrictById(@RequestBody DeleteDistrictByIdRequest request) {
        return DataResult.Success(districtService.deleteDistrictById(request));
    }

    @ApiOperation(value = "检查行政区名字是否存在")
    @PostMapping("checkDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkDistrictName(@RequestBody CheckDistrictNameRequest request) {
        return DataResult.Success(districtService.checkDistrictName(request));
    }
}
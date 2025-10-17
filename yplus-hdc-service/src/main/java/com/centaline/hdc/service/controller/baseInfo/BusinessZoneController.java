package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.businessZone.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import com.centaline.hdc.service.service.baseInfo.BusinessZoneService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 住宅片区
 * */
@Slf4j
@Controller
@RequestMapping("businessZone")
@Api(tags  = "住宅片区")
public class BusinessZoneController {
    @Autowired
    private BusinessZoneService  businessZoneService;

    @ApiOperation(value = "添加住宅片区")
    @PostMapping("addBusinessZone")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.region.edit")
    public DataResult<Integer> addBusinessZone(@RequestBody AddBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.addBusinessZone(request));
    }

    @ApiOperation(value = "更新住宅片区")
    @PostMapping("updateBusinessZone")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.region.edit")
    public DataResult<Integer> updateBusinessZone(@RequestBody UpdateBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.updateBusinessZone(request));
    }

    @ApiOperation(value = "根据住宅片区id删除住宅片区信息")
    @PostMapping("deleteBusinessZone")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.region.edit")
    public DataResult<Integer> deleteBusinessZone(@RequestBody DeleteBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.deleteBusinessZone(request));
    }


    @ApiOperation(value = "检查住宅片区名字是否存在")
    @PostMapping("checkBusinessZoneName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessZoneName(@RequestBody CheckBusinessZoneNameRequest request) {
        return DataResult.Success(businessZoneService.checkBusinessZoneName(request));
    }

    @ApiOperation(value = "搜索住宅片区")
    @PostMapping("searchBusinessZone")
    @ResponseBody
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(@RequestBody SearchBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.searchBusinessZone(request));
    }

    @ApiOperation(value = "根据城市id和片区id查询住宅片区信息")
    @PostMapping("getBusinessZoneById")
    @ResponseBody
    public DataResult<BusinessZonePo> getBusinessZoneById(@RequestBody GetBusinessZoneByIdRequest request) {
        return DataResult.Success(businessZoneService.getBusinessZoneById(request));
    }
}
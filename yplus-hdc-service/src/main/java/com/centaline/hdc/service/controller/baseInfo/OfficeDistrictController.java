package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.officeDistrict.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.OfficeDistrictPo;
import com.centaline.hdc.service.service.baseInfo.OfficeDistrictService;
import com.centaline.hdc.service.service.dubbo.APermissionService;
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
 * 写字楼战区
 * */
@Slf4j
@Controller
@RequestMapping("officeDistrict")
@Api(tags = "写字楼战区")
public class OfficeDistrictController {
    @Autowired
    private OfficeDistrictService officeDistrictService;
    @Autowired
    private APermissionService aPermissionService;

    @ApiOperation(value = "添加写字楼战区")
    @PostMapping("addOfficeDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-district.edit")
    public DataResult<Boolean> addOfficeDistrict(@RequestBody AddOrUpdateOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.addOfficeDistrict(request));
    }

    @ApiOperation(value = "更新写字楼战区")
    @PostMapping("updateOfficeDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-district.edit")
    public DataResult<Boolean> updateOfficeDistrict(@RequestBody AddOrUpdateOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.updateOfficeDistrict(request));
    }

    @ApiOperation(value = "根据id更新写字楼战区")
    @PostMapping("deleteOfficeDistrict")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-district.edit")
    public DataResult<Boolean> deleteOfficeDistrict(@RequestBody DeleteOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.deleteOfficeDistrict(request));
    }


    @ApiOperation(value = "检查写字楼战区名字是否存在")
    @PostMapping("checkOfficeDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkOfficeDistrictName(@RequestBody CheckOfficeDistrictNameRequest request) {
        return DataResult.Success(officeDistrictService.checkOfficeDistrictName(request));
    }

    @ApiOperation(value = "获取所有写字楼战区")
    @PostMapping("getAllOfficeDistrict")
    @ResponseBody
    public DataResult<List<OfficeDistrictPo>> getAllOfficeDistrict(@RequestBody GetAllOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.searchOfficeDistrict(request));
    }

    @ApiOperation(value = "搜索所有写字楼战区")
    @PostMapping("searchOfficeDistrict")
    @ResponseBody
    public DataResult<PageInfo<OfficeDistrictPo>> searchOfficeDistrict(@RequestBody SearchOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.searchByCriteriaForPage(request));
    }

    @ApiOperation(value = "根据id查询写字楼战区")
    @PostMapping("getOfficeDistrictById")
    @ResponseBody
    public DataResult<OfficeDistrictPo> getOfficeDistrictById(@RequestBody GetOfficeDistrictByIdRequest request) {
        return DataResult.Success(officeDistrictService.getOfficeDistrictById(request));
    }
}
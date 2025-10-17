package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.gscope.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.GscopeService;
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
 * 板块
 * */
@Slf4j
@Controller
@RequestMapping("gscope")
@Api(tags="板块")
public class GscopeController {
    @Autowired
    private GscopeService gscopeService;

    /**
     * 增加板块
     */
    @ApiOperation(value = "增加板块")
    @PostMapping("addGscope")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-plate.edit")
    public DataResult<Integer> addGscope(@RequestBody AddGscopeRequest request) {
        return DataResult.Success(gscopeService.addGscope(request));
    }

    /**
     * 根据ID删除板块信息
     */
    @ApiOperation(value = "根据ID删除板块信息")
    @PostMapping("deleteGscopeById")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-plate.edit")
    public DataResult<Integer> deleteGscopeById(@RequestBody DeleteGscopeByIdRequest request) {
        return DataResult.Success(gscopeService.deleteGscopeById(request));
    }

    /**
     * 根据板块ID查找板块信息
     */
    @ApiOperation(value = "根据板块ID查找板块信息")
    @PostMapping("getGscopeById")
    @ResponseBody
    public DataResult<GscopePo> getGscopeById(@RequestBody GetGscopeByIdRequest request) {
        return DataResult.Success(gscopeService.getGscopeById(request));
    }

    /**
     * 搜索板块
     */
    @ApiOperation(value = "搜索板块")
    @PostMapping("searchGscope")
    @ResponseBody
    public DataResult<PageInfo<GscopePo>> searchGscope(@RequestBody SearchGscopeRequest request) {
        return DataResult.Success(gscopeService.searchGscope(request));
    }


    /**
     * 根据城市ID和板块ID更新板块信息
     */
    @ApiOperation(value = "根据城市ID和板块ID更新板块信息")
    @PostMapping("updateGscope")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-plate.edit")
    public DataResult<Integer> updateGscope(@RequestBody UpdateGscopeRequest request) {
        return DataResult.Success(gscopeService.updateGscope(request));
    }

    /**
     * 检查板块名字是否存在
     */
    @ApiOperation(value = "检查板块名字是否存在")
    @PostMapping("checkGscopeName")
    @ResponseBody
    public DataResult<Boolean> checkGscopeName(@RequestBody CheckGscopeNameRequest request) {
        return DataResult.Success(gscopeService.checkGscopeName(request));
    }


    /**
     * 通过行政区ID查询版块信息
     */
    @ApiOperation(value = "通过行政区ID查询板块信息")
    @PostMapping("getGScopeByDistrictId")
    @ResponseBody
    public DataResult<List<GscopePo>> getGScopeByDistrictId(@RequestBody GetGscopeByDistrictIdRequest request) {
        return DataResult.Success(gscopeService.getGScopeByDistrictId(request));
    }
}

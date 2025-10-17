package com.centaline.hdc.service.controller.clean;

import com.centaline.hdc.entity.dto.request.clean.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentResultPo;
import com.centaline.hdc.entity.po.clean.CleanPo;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentPo;
import com.centaline.hdc.service.service.clean.CleanService;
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
 * 清洗工具服务
 * */
@Slf4j
@Controller
@RequestMapping("clean")
@Api(tags="清洗工具")
public class CleanController {
    @Autowired
    private CleanService cleanService;

    /**
     * 搜索清洗工具列表
     */
    @ApiOperation(value = "搜索清洗工具列表")
    @PostMapping("searchClean")
    @ResponseBody
    public DataResult<PageInfo<CleanPo>> searchClean(@RequestBody SearchCleanRequest request) {
        return DataResult.Success(cleanService.searchClean(request));
    }

    /**
     * 导入清洗数据 ImportCleanData
     */
    @ApiOperation(value = "导入清洗数据")
    @PostMapping("importCleanData")
    @ResponseBody
    public DataResult<ImportEstateResult> importCleanData(@RequestBody ImportCleanDataRequest request) {
        return DataResult.Success(cleanService.importCleanData(request));
    }

    /**
     * 对比结果
     */
    @ApiOperation(value = "对比结果")
    @PostMapping("cleanDataDifferent")
    @ResponseBody
    public DataResult<List<CleanDataDifferentPo>> cleanDataDifferent(@RequestBody CleanDataDifferentRequest request) {
        return DataResult.Success(cleanService.cleanDataDifferent(request));
    }

    /**
     * 获取单个清洗楼盘详情
     */
    @ApiOperation(value = "获取单个清洗楼盘详情")
    @PostMapping("getCleanEstateByEstateID")
    @ResponseBody
    public DataResult<CleanPo> getCleanEstateByEstateID(@RequestBody GetCleanEstateByEstateIDRequest request) {
        return DataResult.Success(cleanService.getCleanEstateByEstateID(request));
    }

    /**
     * 导出清洗结果
     */
    @ApiOperation(value = "导出清洗结果")
    @PostMapping("exportCleanDifferent")
    @ResponseBody
    public CleanDataDifferentResultPo exportCleanDifferent(@RequestBody ExportCleanDifferentRequest request){
        return cleanService.exportCleanDifferent(request);
    }
}
package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.line.*;
import com.centaline.hdc.entity.po.baseInfo.LinePo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.LineService;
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
*地铁线
**/
@Slf4j
@Controller
@RequestMapping("line")
@Api(tags="地铁线")
public class LineController {

    @Autowired
    private LineService lineService;

    /**
     * 根据地铁线ID查找地铁线
     **/
    @ApiOperation(value = "根据地铁线ID查找地铁线")
    @PostMapping("getLineById")
    @ResponseBody
    public DataResult<LinePo> getLineById(@RequestBody GetLineByIdRequest request) {
        return DataResult.Success(lineService.getLineById(request));
    }

    /**
     * 添加地铁线
     **/
    @ApiOperation(value = "添加地铁线")
    @PostMapping("addLine")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-route.edit")
    public DataResult<Integer> addLine(@RequestBody AddLineRequest request) {
        return DataResult.Success(lineService.addLine(request));
    }

    /**
     * 根据ID更新地铁线信息
     **/
    @ApiOperation(value = "根据ID更新地铁线信息")
    @PostMapping("updateLine")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-route.edit")
    public DataResult<Integer> updateLine(@RequestBody UpdateLineRequest request) {
        return DataResult.Success(lineService.updateLine(request));
    }

    /**
     * 地铁线搜索
     **/
    @ApiOperation(value = "地铁线搜索")
    @PostMapping("searchLine")
    @ResponseBody
    public DataResult<List<LinePo>> searchLine(@RequestBody SearchLineRequest request) {
        return DataResult.Success(lineService.searchLine(request));
    }

    /**
     * 根据地铁线ID列表批量删除地铁线
     **/
    @ApiOperation(value = "根据地铁线ID列表批量删除地铁线")
    @PostMapping("batchDeleteLine")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-route.edit")
    public DataResult<Integer> batchDeleteLine(@RequestBody BatchDeleteLineRequest request) {
        return DataResult.Success(lineService.batchDeleteLine(request));
    }

    /**
     * 检查地铁线名字是否存在
     **/
    @ApiOperation(value = "检查地铁线名字是否存在")
    @PostMapping("checkLineName")
    @ResponseBody
    public DataResult<Boolean> checkLineName(@RequestBody CheckLineNameRequest request) {
        return DataResult.Success(lineService.checkLineName(request));
    }
}

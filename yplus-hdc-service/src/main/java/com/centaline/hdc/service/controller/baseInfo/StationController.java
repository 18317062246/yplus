package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.station.*;
import com.centaline.hdc.service.service.baseInfo.StationService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StationPo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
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
 * 地铁站服务
 * */
@Slf4j
@Controller
@RequestMapping("station")
@Api(tags="地铁站")
public class StationController {
    @Autowired
    private StationService stationService;

    /**
     * 根据地铁站ID查找地铁站
     */
    @ApiOperation(value = "根据地铁站ID查找地铁站")
    @PostMapping("getStationById")
    @ResponseBody
    public DataResult<StationPo> getStationById(@RequestBody GetStationByIdRequest request) {
        return DataResult.Success(stationService.getStationById(request));
    }

    /**
     * 添加地铁站
     */
    @ApiOperation(value = "添加地铁站")
    @PostMapping("addStation")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.subway-station.edit")
    public DataResult<Integer> addStation(@RequestBody AddStationRequest request) {
        return DataResult.Success(stationService.addStation(request));
    }


    /**
     * 根据ID更新地铁站信息
     */
    @ApiOperation(value = "根据ID更新地铁站信息")
    @PostMapping("updateStation")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.subway-station.edit")
    public DataResult<Integer> updateStation(@RequestBody UpdateStationRequest request) {
        return DataResult.Success(stationService.updateStation(request));
    }


    /**
     * 地铁站搜索
     */
    @ApiOperation(value = "地铁站搜索")
    @PostMapping("searchStation")
    @ResponseBody
    public DataResult<PageInfo<StationPo>> searchStation(@RequestBody SearchStationRequest request) {
        return DataResult.Success(stationService.searchStation(request));
    }

    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    @ApiOperation(value = "根据地铁站ID列表批量删除地铁站")
    @PostMapping("batchDeleteStation")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.subway-station.edit")
    public DataResult<Integer> batchDeleteStation(@RequestBody BatchDeleteStationRequest request) {
        return DataResult.Success(stationService.batchDeleteStation(request));
    }


    /**
     * 检查地铁站名字是否存在
     */
    @ApiOperation(value = "检查地铁站名字是否存在")
    @PostMapping("checkStationName")
    @ResponseBody
    public DataResult<Boolean> checkStationName(@RequestBody CheckStationNameRequest request) {
        return DataResult.Success(stationService.checkStationName(request));
    }
}
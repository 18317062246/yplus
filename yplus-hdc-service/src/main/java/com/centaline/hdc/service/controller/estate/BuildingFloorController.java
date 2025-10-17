package com.centaline.hdc.service.controller.estate;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingFloor.*;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.service.service.estate.BuildingFloorService;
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
 * 栋座楼层
 * */
@Slf4j
@Controller
@RequestMapping("buildingFloor")
@Api(tags="栋座楼层")
public class BuildingFloorController {
    @Autowired
    private BuildingFloorService buildingFloorService;

    /**
     * 获取栋座楼层列表
     */
    @ApiOperation(value = "获取栋座楼层列表")
    @PostMapping("getBuildingFloorByBuildingId")
    @ResponseBody
    public DataResult<List<BuildingFloorPo>> getBuildingFloorByBuildingId(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        return DataResult.Success(buildingFloorService.getBuildingFloorByBuildingId(request));
    }

    /**
     * 获取栋座楼层信息
     */
    @ApiOperation(value = "获取栋座楼层信息")
    @PostMapping("getBuildingFloorByFloorId")
    @ResponseBody
    public DataResult<BuildingFloorPo> getBuildingFloorByFloorId(@RequestBody GetBuildingFloorByFloorIdRequest request) {
        return DataResult.Success(buildingFloorService.getBuildingFloorByFloorId(request));
    }

    /**
     * 批量新增修改楼层动作信息
     */
    @ApiOperation(value = "批量新增修改楼层动作信息")
    @PostMapping("batchAddOrUpdateBuildingFloor")
    @ResponseBody
    public DataResult<Boolean> batchAddOrUpdateBuildingFloor(@RequestBody BatchAddOrUpdateBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.batchAddOrUpdateBuildingFloor(request));
    }

    /**
     * 删除栋座楼层
     */
    @ApiOperation(value = "删除栋座楼层")
    @PostMapping("deleteBuildingFloor")
    @ResponseBody
    public DataResult<Boolean> deleteBuildingFloor(@RequestBody DeleteBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.deleteBuildingFloor(request));
    }

    /**
     * 验证楼层名称
     */
    @ApiOperation(value = "验证楼层名称")
    @PostMapping("checkBuildingFloor")
    @ResponseBody
    public DataResult<Boolean> checkBuildingFloor(@RequestBody CheckBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.checkBuildingFloor(request));
    }

    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    @ApiOperation(value = "批量新增栋座楼层 按起始楼层来")
    @PostMapping("batchGenerateBuildingFloor")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuildingFloor(@RequestBody BatchGenerateBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.batchGenerateBuildingFloor(request));
    }

    /**
     * 新增栋座楼层
     */
    @ApiOperation(value = "新增栋座楼层")
    @PostMapping("addBuildingFloor")
    @ResponseBody
    public DataResult<Boolean> addBuildingFloor(@RequestBody AddBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.addBuildingFloor(request));
    }

    /**
     * 修改栋座楼层
     */
    @ApiOperation(value = "修改栋座楼层")
    @PostMapping("updateBuildingFloor")
    @ResponseBody
    public DataResult<Boolean> updateBuildingFloor(@RequestBody UpdateBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.updateBuildingFloor(request));
    }
}
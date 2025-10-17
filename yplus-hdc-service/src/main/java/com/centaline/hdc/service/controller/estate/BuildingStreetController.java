package com.centaline.hdc.service.controller.estate;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingStreet.AddOrUpdateBuildingStreetRequest;
import com.centaline.hdc.entity.dto.request.buildingStreet.GetBuildingStreetByBuildingIdRequest;
import com.centaline.hdc.entity.po.building.BuildingStreetPo;
import com.centaline.hdc.service.service.baseInfo.BuildingStreetService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 栋座街道
 * */
@Slf4j
@Controller
@RequestMapping("buildingStreet")
@Api(tags="栋座街道")
public class BuildingStreetController {
    @Autowired
    private BuildingStreetService buildingStreetService;

    @ApiOperation(value = "根据BuildingID查找街道关联信息")
    @PostMapping("getBuildingStreetByBuildingId")
    @ResponseBody
    public DataResult<List<BuildingStreetPo>> getBuildingStreetByBuildingId(@RequestBody GetBuildingStreetByBuildingIdRequest request) {
        return DataResult.Success(buildingStreetService.getBuildingStreetByBuildingId(request));
    }

    @ApiOperation(value = "添加/修改/删除栋座街道关联信息")
    @PostMapping("addOrUpdateBuildingStreet")
    @ResponseBody
    public DataResult<Boolean> addOrUpdateBuildingStreet(@RequestBody AddOrUpdateBuildingStreetRequest request) {
        return DataResult.Success(buildingStreetService.addOrUpdateBuildingStreet(request));
    }
}
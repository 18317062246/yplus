package com.centaline.hdc.web.controller;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.buildingFloor.*;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import com.centaline.hdc.entity.vo.BuildingFloorInfoView;
import com.centaline.hdc.web.service.FloorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/floor")
public class FloorController {

    @Autowired
    private FloorService floorService;


    /**
     * 楼层列表
     * @param request
     * @return
     */
    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        PagingResult<BuildingFloorInfoView> pagingResult = floorService.queryBuildingFloorInfoList(request);
        return pagingResult;
    }


    /**
     * 楼层详情
     * @param request
     * @return
     */
    @PostMapping("/detail")
    @ResponseBody
    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(@RequestBody GetBuildingFloorByFloorIdRequest request) {
        DataResult<BuildingFloorPo> dataResult = floorService.queryBuildingFloorDetail(request);
        return dataResult;
    }

    /**
     * 新增编辑楼层
     * @param view
     * @return
     */
    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest view) {
        DataResult<Boolean> dataResult = floorService.editBuildingFloorDetail(view);
        return dataResult;
    }

    /**
     * 批量编辑楼层
     * @param request
     * @return
     */
    @PostMapping("/detail/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditBuildingFloorDetail(@RequestBody BatchAddOrUpdateBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = floorService.batchEditBuildingFloorDetail(request);
        return dataResult;
    }

    @PostMapping("/detail/batch/generatebase")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuildingFloorBase(@RequestBody BatchGenerateBuildingFloorBaseRequest request) {
        DataResult<Boolean> dataResult = floorService.batchGenerateBuildingFloorBase(request);
        return dataResult;
    }

    /**
     * 删除楼层
     * @param request
     * @return
     */
    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteBuildingFloor(@RequestBody DeleteBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = floorService.deleteBuildingFloor(request);
        return dataResult;
    }

    /**
     * 批量生成楼层
     * @param request
     * @return
     */
    @PostMapping("/batchgenerate")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuildingFloor(@RequestBody BatchGenerateBuildingFloorRequest request) {
        return floorService.batchGenerateBuildingFloor(request);
    }

    /**
     * 获取楼层字典
     * @return
     */
    @PostMapping("/mapping/list")
    @ResponseBody
    public DataResult<List<BuildingMappingFloor>> getAllMappingFloor() {
/*        BuildingMappingFloor buildingMappingFloor=new BuildingMappingFloor();
        buildingMappingFloor.setFloorName("20");
        buildingMappingFloor.setSearchFloor("20");
        buildingMappingFloor.setMappingFloorID(82L);

        BuildingMappingFloor buildingMappingFloor2=new BuildingMappingFloor();
        buildingMappingFloor2.setFloorName("3A整层");
        buildingMappingFloor2.setSearchFloor("3");
        buildingMappingFloor2.setMappingFloorID(155L);

        List<BuildingMappingFloor> buildingMappingFloors=new ArrayList<>();
        buildingMappingFloors.add(buildingMappingFloor);
        buildingMappingFloors.add(buildingMappingFloor2);
        return  DataResult.Success(buildingMappingFloors);*/
        return floorService.getAllMappingFloor();
    }


}

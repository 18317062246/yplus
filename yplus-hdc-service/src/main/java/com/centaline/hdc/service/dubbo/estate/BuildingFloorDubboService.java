package com.centaline.hdc.service.dubbo.estate;

import com.centaline.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingFloor.*;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import com.centaline.hdc.service.service.estate.BuildingFloorService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IBuildingFloorDubboService.class)
public class BuildingFloorDubboService implements  IBuildingFloorDubboService {
    @Autowired
    private BuildingFloorService buildingFloorService;

    /**
     * 获取栋座楼层列表
     */
    @Override
    public DataResult<List<BuildingFloorPo>> getBuildingFloorByBuildingId(GetBuildingFloorByBuildingIdRequest request) {
        return DataResult.Success(buildingFloorService.getBuildingFloorByBuildingId(request));
    }

    /**
     * 获取栋座楼层信息
     */
    @Override
    public DataResult<BuildingFloorPo> getBuildingFloorByFloorId(GetBuildingFloorByFloorIdRequest request) {
        return DataResult.Success(buildingFloorService.getBuildingFloorByFloorId(request));
    }

    /**
     * 批量新增修改楼层动作信息
     */
    @Override
    public DataResult<Boolean> batchAddOrUpdateBuildingFloor(BatchAddOrUpdateBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.batchAddOrUpdateBuildingFloor(request));
    }

    /**
     * 删除栋座楼层
     */
    @Override
    public DataResult<Boolean> deleteBuildingFloor(DeleteBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.deleteBuildingFloor(request));
    }

    /**
     * 验证楼层名称
     */
    @Override
    public DataResult<Boolean> checkBuildingFloor(CheckBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.checkBuildingFloor(request));
    }

    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    @Override
    public DataResult<Boolean> batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.batchGenerateBuildingFloor(request));
    }

    /**
     * 批量修改栋座楼层 按起始楼层来
     */
    @Override
    public DataResult<Boolean> batchGenerateBuildingFloorBase(BatchGenerateBuildingFloorBaseRequest request){
        return DataResult.Success(buildingFloorService.batchUpdateBuildingFloorBase(request));
    }

    /**
     * 新增栋座楼层
     */
    @Override
    public DataResult<Boolean> addBuildingFloor(AddBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.addBuildingFloor(request));
    }

    /**
     * 修改栋座楼层
     */
    @Override
    public DataResult<Boolean> updateBuildingFloor(UpdateBuildingFloorRequest request) {
        return DataResult.Success(buildingFloorService.updateBuildingFloor(request));
    }
    /**
     * 获取楼层字典
     */
    @Override
    public DataResult<List<BuildingMappingFloor>> getAllMappingFloor() {
        return DataResult.Success(buildingFloorService.getAllMappingFloor());
    }
}

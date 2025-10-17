package com.centaline.hdc.dubbo.impl.estate;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingFloor.*;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;

import java.util.List;

/**
 * 栋座楼层
 * */
public interface IBuildingFloorDubboService {
    /**
     * 获取栋座楼层列表
     */
    DataResult<List<BuildingFloorPo>> getBuildingFloorByBuildingId(GetBuildingFloorByBuildingIdRequest request);

    /**
     * 获取栋座楼层信息
     */
    DataResult<BuildingFloorPo> getBuildingFloorByFloorId(GetBuildingFloorByFloorIdRequest request);

    /**
     * 批量新增修改楼层动作信息
     */
    DataResult<Boolean> batchAddOrUpdateBuildingFloor(BatchAddOrUpdateBuildingFloorRequest request);

    /**
     * 删除栋座楼层
     */
    DataResult<Boolean> deleteBuildingFloor(DeleteBuildingFloorRequest request);

    /**
     * 验证楼层名称
     */
    DataResult<Boolean> checkBuildingFloor(CheckBuildingFloorRequest request);

    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    DataResult<Boolean> batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request);
    /**
     * 批量修改栋座楼层基本信息
     */
    DataResult<Boolean> batchGenerateBuildingFloorBase(BatchGenerateBuildingFloorBaseRequest request);

    /**
     * 新增栋座楼层
     */
    DataResult<Boolean> addBuildingFloor(AddBuildingFloorRequest request);

    /**
     * 修改栋座楼层
     */
    DataResult<Boolean> updateBuildingFloor(UpdateBuildingFloorRequest request);

    /**
     * 获取所有楼层字典
     */
    DataResult<List<BuildingMappingFloor>> getAllMappingFloor();
}
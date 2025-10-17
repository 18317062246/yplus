package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import com.centaline.hdc.entity.po.building.GenerateBuildingFloorPo;
import com.centaline.hdc.entity.po.house.UpdateBuildingAndFloorByHouseAPlusIdPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 栋座
 * */
@Repository
public interface BuildingFloorMapper {
    Long insert(BuildingFloorPo t);

    Integer updateById(BuildingFloorPo t);
    Integer updateBatchById(BuildingFloorPo t);

    Integer updateBatchByIds(@Param("t")BuildingFloorPo t,@Param("floorIds")List<Long> floorIds);

    Integer deleteForIds(@Param("ids") List<Integer> floorIds, @Param("userNo") String userNo, @Param("userName") String userName);

    Integer deleteForBuildingId(@Param("buildingID") Long buildingID, @Param("userNo") String userNo, @Param("userName") String userName);

    List<BuildingFloorPo> getByBuildingId(Long integer);

    List<String> getSimpleByBuildingId(Long integer);

    List<BuildingMappingFloor> getMappingFloorByList(@Param("floorNames") List<String> floorNames);

    List<BuildingMappingFloor> getAllMappingFloor();

    Integer getByBuildingIdCount(Long integer);

    BuildingFloorPo getById(Integer integer);

    Integer checkFloorName(@Param("buildingID") Long buildingID, @Param("floorName") String floorName);
    BuildingFloorPo getBuildingFloorByFloorName(@Param("buildingID") Long buildingID, @Param("floorName") String floorName);


    List<Integer> batchAdd(GenerateBuildingFloorPo po);

    Integer batchAddByBuildingId(@Param("buildingID") Long buildingID);

    Integer  updateBuildingFloorElectricityAndWaterTypeForHouseId(UpdateBuildingAndFloorByHouseAPlusIdPo po);

    Integer batchUpdateBuildingFloorBase(@Param("buildingID") Long buildingID,@Param("floorIds") List<Long> floorIds, @Param("t") GenerateBuildingFloorPo t);

}
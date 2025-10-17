package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.building.BuildingStreetPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * 栋座街道
 * */
@Repository
public interface BuildingStreetMapper {
    List<BuildingStreetPo> getByBuildingId(@Param("buildingId") Long buildingId);

    int markForDelete(@Param("buildingId") Integer buildingId);

    int updateById(BuildingStreetPo po);
    int insert(BuildingStreetPo po);
}
package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.MapPointsPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MapPointsMapper {
    /**
     * 获取坐标最近的板块信息
     */
    List<MapPointsPo> getMapPointsDistanceForGscope(MapPointsPo po);

    /**
     * 获取坐标最近的片区信息
     */
    List<MapPointsPo> getMapPointsDistanceForZone(MapPointsPo po);

    /**
     * 获取板块所有围栏坐标
     */
    List<MapPointsPo> getMapPointsByGscopeId(@Param("ids") List<Integer> ids);

    /**
     * 获取片区所有围栏坐标
     */
    List<MapPointsPo> getMapPointsByZoneId(@Param("ids") List<Integer> ids);
}
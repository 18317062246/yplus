package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.baseInfo.MapPointsPo;
import com.centaline.hdc.service.mapper.MapPointsMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 地图围栏坐标DAO
 * */
@Component
@DS("hdc")
public class MapPointsDao {
    @Resource
    private MapPointsMapper mapPointsMapper;


    /**
     * 获取坐标最近的板块信息
     */
    public List<MapPointsPo> getMapPointsDistanceForGscope(MapPointsPo po) {
        return mapPointsMapper.getMapPointsDistanceForGscope(po);
    }

    /**
     * 获取坐标最近的片区信息
     */
    public List<MapPointsPo> getMapPointsDistanceForZone(MapPointsPo po) {
        return mapPointsMapper.getMapPointsDistanceForZone(po);
    }

    /**
     * 获取板块所有围栏坐标
     */
    public List<MapPointsPo> getMapPointsByGscopeId(List<Integer> ids) {
        return mapPointsMapper.getMapPointsByGscopeId(ids);
    }

    /**
     * 获取片区所有围栏坐标
     */
    public List<MapPointsPo> getMapPointsByZoneId(List<Integer> ids) {
        return mapPointsMapper.getMapPointsByZoneId(ids);
    }
}

package com.centaline.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.building.BuildingUplinkInfoPo;
import com.centaline.hdc.service.mapper.BuildingUplinkInfoMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 楼盘
 */
@Component
@DS("hdc")
public class BuildingUplinkInfoDao {
    @Resource
    private BuildingUplinkInfoMapper buildingUplinkInfoMapper;


    /**
     * 根据buildingId获取信息
     */
    public BuildingUplinkInfoPo getByBuildingId(Long buildingId) {
        return buildingUplinkInfoMapper.getByBuildingId(buildingId);
    }

    /**
     * 根据buildingId获取是否存在
     */
    public Integer getCountByBuildingId(Long buildingId) {
        return buildingUplinkInfoMapper.getCountByBuildingId(buildingId);
    }


    /**
     * 添加
     */
    public Integer insert(BuildingUplinkInfoPo po) {
        return buildingUplinkInfoMapper.insert(po);
    }

    /**
     * 修改
     */
    public Integer updateById(BuildingUplinkInfoPo po) {
        return buildingUplinkInfoMapper.updateById(po);
    }
}
package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.building.BuildingUplinkInfoPo;
import org.springframework.stereotype.Repository;

/**
 * 栋座表附加工商写字楼信息
 * */
@Repository
public interface BuildingUplinkInfoMapper {

     /**
      * 根据buildingId获取信息
      * */
     BuildingUplinkInfoPo getByBuildingId(Long buildingId);

     /**
      * 根据buildingId获取是否存在
      * */
     Integer getCountByBuildingId(Long buildingId);

     /**
      * 添加
      * */
     Integer insert(BuildingUplinkInfoPo po);
     /**
      * 修改
      * */
     Integer updateById(BuildingUplinkInfoPo po);
}

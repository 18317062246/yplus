package com.centaline.hdc.dubbo.impl.estate;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingStreet.AddOrUpdateBuildingStreetRequest;
import com.centaline.hdc.entity.dto.request.buildingStreet.GetBuildingStreetByBuildingIdRequest;
import com.centaline.hdc.entity.po.building.BuildingStreetPo;

import java.util.List;

/**
 * 栋座街道
 * */
public interface IBuildingStreetDubboService {

    /**
     * 根据BuildingID查找街道关联信息
     */
    DataResult<List<BuildingStreetPo>> getBuildingStreetByBuildingId(GetBuildingStreetByBuildingIdRequest request);

    /**
     * 添加/修改/删除栋座街道关联信息
     */
    DataResult<Boolean> addOrUpdateBuildingStreet(AddOrUpdateBuildingStreetRequest request);
}

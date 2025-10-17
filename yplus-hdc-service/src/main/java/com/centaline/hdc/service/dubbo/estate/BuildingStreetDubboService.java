package com.centaline.hdc.service.dubbo.estate;

import com.centaline.hdc.dubbo.impl.estate.IBuildingStreetDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingStreet.AddOrUpdateBuildingStreetRequest;
import com.centaline.hdc.entity.dto.request.buildingStreet.GetBuildingStreetByBuildingIdRequest;
import com.centaline.hdc.entity.po.building.BuildingStreetPo;
import com.centaline.hdc.service.service.baseInfo.BuildingStreetService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IBuildingStreetDubboService.class)
public class BuildingStreetDubboService implements IBuildingStreetDubboService {
    @Autowired
    private BuildingStreetService buildingStreetService;

    /**
     * 根据BuildingID查找街道关联信息
     */
    @Override
    public DataResult<List<BuildingStreetPo>> getBuildingStreetByBuildingId(GetBuildingStreetByBuildingIdRequest request) {
        return DataResult.Success(buildingStreetService.getBuildingStreetByBuildingId(request));
    }

    /**
     * 添加/修改/删除栋座街道关联信息
     */
    @Override
    public DataResult<Boolean> addOrUpdateBuildingStreet(AddOrUpdateBuildingStreetRequest request) {
        return DataResult.Success(buildingStreetService.addOrUpdateBuildingStreet(request));
    }
}

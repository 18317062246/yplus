package com.centaline.hdc.web.service;

import com.centaline.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.centaline.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.buildingFloor.*;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import com.centaline.hdc.entity.vo.BuildingFloorInfoView;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.utils.RestTemplateUtils;
import com.centaline.hdc.web.utils.ConvertUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


@Service
public class FloorService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingDubboService buildingDubboService;

    @DubboReference(interfaceClass = IBuildingFloorDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingFloorDubboService buildingFloorDubboService;

    @DubboReference(interfaceClass = IHouseDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IHouseDubboService houseDubboService;


    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(GetBuildingFloorByBuildingIdRequest request){

        DataResult<List<BuildingFloorPo>> result = new DataResult<>();
        result= buildingFloorDubboService.getBuildingFloorByBuildingId(request);
        return ConvertUtils.BuildingFloorPosToBuildingFloorInfoViews(result) ;
    }

    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        if(request.getModel().getFloorID()!=null&& request.getModel().getFloorID()>0){
            UpdateBuildingFloorRequest updateBuildingFloorRequest=new UpdateBuildingFloorRequest();
            updateBuildingFloorRequest.setModel(request.getModel());
            result= buildingFloorDubboService.updateBuildingFloor(updateBuildingFloorRequest);
        }
        else{
            result= buildingFloorDubboService.addBuildingFloor(request);
        }

        return result;
    }

    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(GetBuildingFloorByFloorIdRequest request){

        DataResult<BuildingFloorPo> result = new DataResult<>();
        result= buildingFloorDubboService.getBuildingFloorByFloorId(request);
        return ConvertUtils.BuildingFloorPoToBuildingFloorDetailView(result);
    }

    public DataResult<Boolean> batchEditBuildingFloorDetail(BatchAddOrUpdateBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result= buildingFloorDubboService.batchAddOrUpdateBuildingFloor(request);
        return result;
    }

    public DataResult<Boolean> batchGenerateBuildingFloorBase(BatchGenerateBuildingFloorBaseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result= buildingFloorDubboService.batchGenerateBuildingFloorBase(request);
        return result;
    }

    public DataResult<Boolean> deleteBuildingFloor(DeleteBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result= buildingFloorDubboService.deleteBuildingFloor(request);
        return result;
    }

    public DataResult<Boolean> batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingFloorDubboService.batchGenerateBuildingFloor(request);
        return result;
    }

    public DataResult<List<BuildingMappingFloor>> getAllMappingFloor() {
        return buildingFloorDubboService.getAllMappingFloor();
    }

}

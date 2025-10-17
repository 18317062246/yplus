package com.centaline.hdc.web.service;

import com.centaline.hdc.entity.dto.request.building.*;
import com.centaline.hdc.entity.vo.EstateFrameBuildingDetailView;
import com.centaline.hdc.entity.vo.EstateFrameBuildingInfoView;
import com.centaline.hdc.entity.vo.EstateFrameDetailView;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.centaline.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.centaline.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.building.BuildingUplinkInfoPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.utils.ConvertUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Service
public class BuildingService {


    @Autowired
    private DictionaryService dictionaryService;

    @Autowired
    private EstateFrameService estateFrameService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingDubboService buildingDubboService;

    @DubboReference(interfaceClass = IBuildingFloorDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingFloorDubboService buildingFloorDubboService;

    @DubboReference(interfaceClass = IHouseDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IHouseDubboService houseDubboService;




    public DataResult<Boolean> batchSetLockBuilding(BatchSetLockBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingDubboService.batchSetLockBuilding(request);
        return result;
    }

    public DataResult<Boolean> batchGenerateBuilding(BatchGenerateBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingDubboService.batchGenerateBuilding(request);
        return result;
    }

    public DataResult<Boolean> batchTransferBuilding( BatchTransferBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingDubboService.batchTransferBuilding(request);
        return result;
    }

    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(SearchBuildingRequest request) {
        //特殊处理一页0条的情况
        if (request != null && request.getPageSize() == 0) {
            return PagingResult.Success(new ArrayList<>());
        }
        DataResult<PageInfo<BuildingPo>> result = new DataResult<>();
        result = buildingDubboService.searchBuilding(request);
        return ConvertUtils.BuildingPosToEstateFrameBuildingInfoViews(result);
    }

    public DataResult<Boolean> editEstateFrameBuildingDetail(List<EstateFrameBuildingDetailView> views) {
        DataResult<Boolean> result = new DataResult<>();
        BatchAddBuildingRequest batchAddBuildingRequest = new BatchAddBuildingRequest();
        List<BuildingPo> buildings = new ArrayList<>();
        boolean isEdit = false;
        if(views.size()<1){
            return DataResult.Fail(-1,"新增栋座数量不能为0");
        }
        for (EstateFrameBuildingDetailView view : views) {
            if (view.getBuildingID() != null && view.getBuildingID() > 0) {
                isEdit = true;
                EditBuildingRequest editBuildingRequest = new EditBuildingRequest();
                BuildingPo buildingPo = new BuildingPo();

                DataResult<BuildingPo> buildingPoDataResult = new DataResult<>();
                GetBuildingByIdRequest getBuildingByIdRequest=new GetBuildingByIdRequest();
                getBuildingByIdRequest.setBuildingId(view.getBuildingID());
                buildingPoDataResult = buildingDubboService.getBuildingById(getBuildingByIdRequest);
                if(buildingPoDataResult.getResultNo()==0){
                    buildingPo=buildingPoDataResult.getResult();

                }
                else{
                    return DataResult.Fail(buildingPoDataResult.getResultNo(),buildingPoDataResult.getMessage(),false);
                }


                buildingPo.setBuildingName(view.getBuildingName()==null?buildingPo.getBuildingName():view.getBuildingName());
                buildingPo.setCertName(view.getCertName()==null?buildingPo.getCertName():view.getCertName());
                buildingPo.setStartFloor(view.getStartFloor()==null?buildingPo.getStartFloor():view.getStartFloor());
                buildingPo.setTotalFloors(view.getTotalFloors()==null?buildingPo.getTotalFloors():ConvertUtils.SetNull(view.getTotalFloors()));
                buildingPo.setCompleteYear(view.getCompleteYear()==null?buildingPo.getCompleteYear():ConvertUtils.SetNull(view.getCompleteYear()));
                buildingPo.setRoomNoRule(view.getRoomNoRule()==null?buildingPo.getRoomNoRule():ConvertUtils.SetNull(view.getRoomNoRule()));
                buildingPo.setDenyAdd(view.getCbxDenyAdd()==null?buildingPo.getDenyAdd():ConvertUtils.StringToBool(view.getCbxDenyAdd()));
                buildingPo.setDenyDelete(view.getCbxDenyDelete()==null?buildingPo.getDenyDelete():ConvertUtils.StringToBool(view.getCbxDenyDelete()));
                buildingPo.setBuildingID(view.getBuildingID()==null?buildingPo.getBuildingID():view.getBuildingID());
                buildingPo.setEstateID(view.getEstateID()==null?buildingPo.getEstateID():view.getEstateID());
                buildingPo.setStairType(view.getStairType()==null?buildingPo.getStairType():ConvertUtils.SetNull(view.getStairType()));
                buildingPo.setBuildingType(view.getBuildingType()==null?buildingPo.getBuildingType():ConvertUtils.SetNull(Integer.parseInt(view.getBuildingType())));
                BuildingUplinkInfoPo buildingUplinkInfoPo = buildingPo.getUplinkInfo();
                if(buildingUplinkInfoPo!=null){
                    buildingUplinkInfoPo.setAddress(view.getAddress()==null?buildingUplinkInfoPo.getAddress():view.getAddress());
                }
                else{
                    if(view.getAddress()!=null){
                        buildingUplinkInfoPo=new BuildingUplinkInfoPo();
                        buildingUplinkInfoPo.setAddress(view.getAddress());
                    }
                }

                buildingPo.setUplinkInfo(buildingUplinkInfoPo);
                buildingPo.setElevatorNumber(view.getElevatorNumber()==null?buildingPo.getElevatorNumber():ConvertUtils.SetNull(view.getElevatorNumber()));
                buildingPo.setElevatorRoomNumber(view.getElevatorRoomNumber()==null?buildingPo.getElevatorRoomNumber():ConvertUtils.SetNull(view.getElevatorRoomNumber()));
                buildingPo.setBuildingType(view.getBuildingType()==null?buildingPo.getBuildingType():ConvertUtils.SetNull(Integer.parseInt(view.getBuildingType())));

                buildingPo.setNoPublicSale(view.getNoPublicSale() == null ? buildingPo.getNoPublicSale() : ConvertUtils.StringToBool(view.getNoPublicSale()));
                buildingPo.setNoPublicRent(view.getNoPublicRent() == null ? buildingPo.getNoPublicRent() : ConvertUtils.StringToBool(view.getNoPublicRent()));


                editBuildingRequest.setModel(buildingPo);
                result = buildingDubboService.editBuilding(editBuildingRequest);
            }
            else {
                SearchEnumItemRequest searchEnumItemRequest =new SearchEnumItemRequest();
                searchEnumItemRequest.setEnumName(StringConstants.BuildingType);
                PagingResult<EnumItemPo> puEnumItemPosDataResult= dictionaryService.queryEnumItemPosNew(searchEnumItemRequest);
                if(puEnumItemPosDataResult.getResultNo()==0){
                    BuildingPo buildingPo = new BuildingPo();
                    buildingPo.setBuildingName(view.getBuildingType()!=null&& Objects.equals(view.getBuildingType(), StringConstants.CHE_WEI) ?view.getBuildingCarportName(): view.getBuildingName());
                    buildingPo.setCertName(view.getCertName());
                    buildingPo.setStartFloor(view.getStartFloor());
                    buildingPo.setTotalFloors(view.getTotalFloors());
                    // 车位不需要竣工年份
                    if(!view.getBuildingType().equals("车位")){
                        buildingPo.setCompleteYear(view.getCompleteYear());
                    }
                    buildingPo.setRoomNoRule(view.getRoomNoRule());
                    buildingPo.setBuildingID(view.getBuildingID());
                    buildingPo.setEstateID(view.getEstateID());
                    buildingPo.setCertName(view.getCertName());
                    buildingPo.setElevatorNumber(view.getElevatorNumber());
                    buildingPo.setElevatorRoomNumber(view.getElevatorRoomNumber());
                    BuildingUplinkInfoPo buildingUplinkInfoPo = new BuildingUplinkInfoPo();
                    buildingUplinkInfoPo.setAddress(view.getAddress());
                    buildingPo.setUplinkInfo(buildingUplinkInfoPo);
                    buildingPo.setStairType(view.getSelectStairType());
                    puEnumItemPosDataResult.getData().stream().filter(t -> Objects.equals(t.getItemName(), view.getBuildingType())).findFirst().ifPresent(puEnumItemPoDataResult -> buildingPo.setBuildingType(puEnumItemPoDataResult.getItemID()));

                    buildingPo.setNoPublicSale(view.getNoPublicSale() == null ? buildingPo.getNoPublicSale() : ConvertUtils.StringToBool(view.getNoPublicSale()));
                    buildingPo.setNoPublicRent(view.getNoPublicRent() == null ? buildingPo.getNoPublicRent() : ConvertUtils.StringToBool(view.getNoPublicRent()));


                    buildings.add(buildingPo);
                }
                else{
                    result=DataResult.Fail(puEnumItemPosDataResult.getResultNo(),puEnumItemPosDataResult.getMessage());
                    return result;
                }
            }
        }

        if (!isEdit) {
            batchAddBuildingRequest.setBuildings(buildings);
            batchAddBuildingRequest.setPropertyUsage(views.get(0).getPropertyUsage()==null?null:Integer.parseInt(views.get(0).getPropertyUsage()));
            result =buildingDubboService.batchAddBuilding(batchAddBuildingRequest);
        }


        return result;
    }

    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(GetBuildingByIdRequest request) {

        DataResult<BuildingPo> result = new DataResult<>();
        result = buildingDubboService.getBuildingById(request);
        DataResult<EstateFrameBuildingDetailView> estateFrameBuildingDetailViewDataResult = ConvertUtils.BuildingPoToEstateFrameBuildingDetailView(result);

        if (estateFrameBuildingDetailViewDataResult.getResultNo() == 0 && estateFrameBuildingDetailViewDataResult.getResult() != null) {
            GetEstateByIdRequest getEstateByIdRequest = new GetEstateByIdRequest();
            getEstateByIdRequest.setEstateId(estateFrameBuildingDetailViewDataResult.getResult().getEstateID());
            DataResult<EstateFrameDetailView> estateFrameDetailViewDataResult = estateFrameService.queryEstateFrameDetail(getEstateByIdRequest);
            if (estateFrameDetailViewDataResult.getResultNo() == 0 && estateFrameDetailViewDataResult.getResult() != null) {
                estateFrameBuildingDetailViewDataResult.getResult().setEstateName(estateFrameDetailViewDataResult.getResult().getEstateName());
                estateFrameBuildingDetailViewDataResult.getResult().setDistrictName(estateFrameDetailViewDataResult.getResult().getDistrictName());
                estateFrameBuildingDetailViewDataResult.getResult().setZoneName(estateFrameDetailViewDataResult.getResult().getZoneName());
                estateFrameBuildingDetailViewDataResult.getResult().setGscopeName(estateFrameDetailViewDataResult.getResult().getGscopeName());
            }
            else{
                estateFrameBuildingDetailViewDataResult.setResultNo(estateFrameDetailViewDataResult.getResultNo());
                estateFrameBuildingDetailViewDataResult.setMessage(estateFrameDetailViewDataResult.getMessage());
            }

        }
        return estateFrameBuildingDetailViewDataResult;
    }

    public DataResult<Boolean> deleteEstateFrameBuilding(DeleteBuildingRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result =buildingDubboService.deleteBuilding(request);
        return result;
    }

    public DataResult<Boolean> batchMergeBuilding(BatchMergeBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingDubboService.batchMergeBuilding(request);
        return result;
    }

    public DataResult<Boolean> updateBuildingCompleteYear( UpdateBuildingCompleteYearRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingDubboService.updateBuildingCompleteYear(request);
        return result;
    }



}

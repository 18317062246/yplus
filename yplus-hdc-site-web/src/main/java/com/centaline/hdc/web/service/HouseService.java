package com.centaline.hdc.web.service;

import com.centaline.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.centaline.hdc.entity.dto.request.house.*;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.house.*;
import com.centaline.hdc.entity.vo.*;
import com.centaline.hdc.web.config.WebPageConfig;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.centaline.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.estate.GetHouseTypeImgReguest;
import com.centaline.hdc.entity.dto.request.estateFrame.BindHouseTypeImageRequest;
import com.centaline.hdc.entity.dto.request.estateFrame.QueryHouseTypeImageListRequest;
import com.centaline.hdc.entity.dto.request.estateFrame.QueryRoomGroupByFloorListRequest;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.utils.ConvertUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class HouseService {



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

    @Resource
    private WebPageConfig webPageConfig;

    public  DataResult<Boolean> batchTransferHouse(BatchTransferHouseRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result= houseDubboService.batchTransferHouse(request);
        return result;
    }

    public DataResult<Boolean> batchUpdateHouseRoomNo(BatchUpdateHouseRoomNoRequest request) {
        return houseDubboService.batchUpdateHouseRoomNo(request);
    }

    public PagingResult<RoomInfoView> queryRoomInfoList(SearchHouseRequest request) {
        DataResult<PageInfo<HousePo>> result = new DataResult<>();
        if ((request.getPageSize() == null && request.getPageIndex() == null)||(request.getPageSize() == 0 && request.getPageIndex() == 0)) {
            SearchHouseListRequest searchHouseListRequest = new SearchHouseListRequest();
            searchHouseListRequest.setBuildingID(request.getBuildingID());
            return queryRoomInfoList(searchHouseListRequest);
        } else {
            result = houseDubboService.searchHouse(request);
            return ConvertUtils.HousePosToRoomInfoViews(result);
        }
    }

    public PagingResult<RoomInfoView> queryRoomInfoList(SearchHouseListRequest request){
        DataResult<List<HousePo>> result = new DataResult<>();
        result= houseDubboService.searchHouseList(request);
        return ConvertUtils.HousePoListToRoomInfoViews(result) ;
    }

    public DataResult<RoomDetailView> queryRoomDetail(GetHouseByIdRequest request){

        DataResult<HousePo> result = new DataResult<>();
        result= houseDubboService.getHouseById(request);
        return ConvertUtils.HousePoToRoomDetailView(result);
    }

    public DataResult<Boolean> batchSetLockHouse(BatchSetLockHouseRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result=houseDubboService.batchSetLockHouse(request);
        return result;
    }

    public DataResult<Boolean> editRoomDetail(RoomDetailView view){
        DataResult<Boolean> result = new DataResult<>();
        if(Objects.equals(view.getRoomSingle(), StringConstants.roomSingle)){
            HousePo housePo=new HousePo();

            housePo.setFloor(view.getFloor());
            housePo.setRoomNumber(view.getRoomNumber());
            housePo.setBalconyNumber(view.getBalconyNumber());
            housePo.setHallNumber(view.getHallNumber());
            housePo.setToiletNumber(view.getToiletNumber());
            housePo.setActualArea(view.getActualArea());
            housePo.setBuildingArea(view.getBuildingArea());
            housePo.setBuildingID(view.getBuildingID());
            housePo.setHouseRightName(view.getHouseRightName());
            housePo.setRoomNo(view.getRoomNo());
            housePo.setFloor(view.getFloor());
            housePo.setIsNewHouse(ConvertUtils.StringToBool(view.getIsNewHouse()));
            housePo.setIsDuplexHouse(ConvertUtils.StringToBool(view.getIsDuplexHouse()));
            housePo.setIsLock(ConvertUtils.StringToBool(view.getIsLock()));
            housePo.setIsSpecialRoomNo(ConvertUtils.StringToBool(view.getIsSpecialRoomNo()));
            housePo.setHouseID(view.getHouseId());
            housePo.setDirection(view.getDirection());
            housePo.setFloorName(view.getFloor().toString());
            housePo.setNoPublicSale(ConvertUtils.StringToBool(view.getNoPublicSale()));
            housePo.setNoPublicRent(ConvertUtils.StringToBool(view.getNoPublicRent()));
            housePo.setKitchenNumber(view.getKitchenNumber());

            if(view.getHouseId()!=null&& view.getHouseId()>0){
                EditHouseRequest addHouseRequest=new EditHouseRequest();
                addHouseRequest.setModel(housePo);
                result= houseDubboService.editHouse(addHouseRequest);
            }
            else{
                AddHouseRequest editHouseRequest=new AddHouseRequest();
                editHouseRequest.setModel(housePo);
                result= houseDubboService.addHouse(editHouseRequest);
            }
        }
        else{
            BatchGenerateHouseRequest batchGenerateHouseRequest=new BatchGenerateHouseRequest();
            GenerateHousePo generateHousePo=new GenerateHousePo();
            generateHousePo.setFloorFrom(view.getFloorFrom()==null?view.getFloor():view.getFloorFrom());
            generateHousePo.setFloorTo(view.getFloorTo()==null?view.getFloor():view.getFloorTo());
            generateHousePo.setFloor(view.getFloor());
            generateHousePo.setRoomNoTo(view.getRoomNoTo());
            generateHousePo.setRoomNoFrom(view.getRoomNoFrom());
            generateHousePo.setRoomNumber(view.getRoomNumber());
            generateHousePo.setBalconyNumber(view.getBalconyNumber());
            generateHousePo.setHallNumber(view.getHallNumber());
            generateHousePo.setToiletNumber(view.getToiletNumber());
            generateHousePo.setActualArea(view.getActualArea());
            generateHousePo.setBuildingArea(view.getBuildingArea());
            generateHousePo.setBuildingID(view.getBuildingID());
            generateHousePo.setIsNewHouse(ConvertUtils.StringToBool( view.getIsNewHouse()));
            generateHousePo.setIsLock(ConvertUtils.StringToBool(view.getIsLock()));
            generateHousePo.setNamePrefix(view.getNamePrefix());
            generateHousePo.setDirection(view.getDirectionBatch());
            generateHousePo.setExcludeFloorNumber(view.getExcludeFloorNumber());
            generateHousePo.setExcludeRoomNumber(view.getExcludeRoomNumber());
            batchGenerateHouseRequest.setModel(generateHousePo);
            generateHousePo.setNoPublicSale(ConvertUtils.StringToBool(view.getNoPublicSale()));
            generateHousePo.setNoPublicRent(ConvertUtils.StringToBool(view.getNoPublicRent()));
            result= houseDubboService.batchGenerateHouse(batchGenerateHouseRequest);
        }
        return result;
    }



    public DataResult<Boolean> deleteRoom(DeleteHouseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result= houseDubboService.deleteHouse(request);
        return result;
    }


    public DataResult<List<ORMHouseIDPo>> getAPlusHouseMapping(GetAPlusHouseMappingRequest request) {
        return houseDubboService.getAPlusHouseMapping(request);
    }

    public DataResult<Boolean> mergeHouse(@RequestBody MergeHouseRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= houseDubboService.mergeHouse(request);
        return result;
    }


    public PagingResult<RoomGroupByFloorView> queryRoomGroupByFloorList(QueryRoomGroupByFloorListRequest request){


        SearchHouseListRequest searchHouseListRequest=new SearchHouseListRequest();
        searchHouseListRequest.setBuildingID(request.getBuildingID());

        List<RoomGroupByFloorView> roomGroupByFloorViews=new ArrayList<>();

        PagingResult<RoomInfoView>  result= queryRoomInfoList(searchHouseListRequest);

        GetBuildingFloorByBuildingIdRequest getBuildingFloorByBuildingIdRequest=new GetBuildingFloorByBuildingIdRequest();
        getBuildingFloorByBuildingIdRequest.setBuildingId(request.getBuildingID());
        DataResult<List<BuildingFloorPo>> buildingFloorsDataResult = buildingFloorDubboService.getBuildingFloorByBuildingId(getBuildingFloorByBuildingIdRequest);
        List<BuildingFloorPo> buildingFloorPos=new ArrayList<>();
        if(buildingFloorsDataResult.getResultNo()==0){
            buildingFloorPos=buildingFloorsDataResult.getResult();
        }

        if(result.getResultNo()==0){
            List<RoomInfoView> roomInfoViews= result.getData();
            Map<Integer, List<RoomInfoView>> stringListMap= roomInfoViews.stream().collect(Collectors.groupingBy(RoomInfoView::getFloor));
            List<RoomGroupByFloorView> finalRoomGroupByFloorViews = roomGroupByFloorViews;
            List<BuildingFloorPo> finalBuildingFloorPos = buildingFloorPos;
            stringListMap.forEach((Integer key, List<RoomInfoView> values) ->
            {
                BuildingFloorPo finalBuildingFloorPo= finalBuildingFloorPos.stream().filter(t->t.getFloorName().equals(key.toString())).findFirst().orElse(null);

                RoomGroupByFloorView roomGroupByFloorView=new RoomGroupByFloorView();
                roomGroupByFloorView.setFloor(key.toString());
                roomGroupByFloorView.setBuildingID(request.getBuildingID());


                int i=0;
                for (RoomInfoView value : values){
                    i++;
                    if(finalBuildingFloorPo!=null&& "住宅".equals(finalBuildingFloorPo.getEstateBusinessTypeStr())){
                        value.setIsJump(true);
                        value.setJumpUrl(webPageConfig.MAX_PROPERTY_DETAILS_URL+value.getAplusID());
                    }
                    value.setColumn(i);
                }
                roomGroupByFloorView.setRooms(values);
                finalRoomGroupByFloorViews.add(roomGroupByFloorView);
            });
            roomGroupByFloorViews=roomGroupByFloorViews.stream().sorted(Comparator.comparing((RoomGroupByFloorView temp) ->Integer.parseInt(temp.getFloor())).reversed()).collect(Collectors.toList());
            return PagingResult.Success(roomGroupByFloorViews);
        }
        else {
            return PagingResult.Fail(result);
        }

    }

    public DataResult<Boolean> bindHouseTypeImage(BindHouseTypeImageRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        if (request.getState()!=null&& request.getState() == 1) {
            SetHouseTypeImgLinkRequest setHouseTypeImgLinkRequest=new SetHouseTypeImgLinkRequest();
            List<SetHouseTypeImgLinkPo> setHouseTypeImgLinkPos=new ArrayList<>();

            for (Long roomCode :request.getRoomCodes()){
                for (Long houseTypeImgID  :request.getHouseTypeImgIDs()){
                    SetHouseTypeImgLinkPo setHouseTypeImgLinkPo=new SetHouseTypeImgLinkPo();
                    setHouseTypeImgLinkPo.setHouseID(roomCode);
                    setHouseTypeImgLinkPo.setHouseTypeImgID(houseTypeImgID);
                    setHouseTypeImgLinkPos.add(setHouseTypeImgLinkPo);
                }

            }
            setHouseTypeImgLinkRequest.setHouseTypeImgs(setHouseTypeImgLinkPos);
            result= houseDubboService.setHouseTypeImgLink(setHouseTypeImgLinkRequest);
        } else {
            CancelHouseTypeImgLinkRequest cancelHouseTypeImgLinkRequest = new CancelHouseTypeImgLinkRequest();
            cancelHouseTypeImgLinkRequest.setHouseIds(request.getRoomCodes());
            result= houseDubboService.cancelHouseTypeImgLink(cancelHouseTypeImgLinkRequest);
        }

        return result;
    }

    public DataResult<Boolean> batchEditRoomDetail(BatchUpdateHouseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result= houseDubboService.batchUpdateHouse(request);
        return result;
    }

    public PagingResult<HouseTypeImgView> queryHouseTypeImageList(QueryHouseTypeImageListRequest request) {
        GetHouseTypeImgReguest getHouseTypeImgReguest=new GetHouseTypeImgReguest();
        getHouseTypeImgReguest.setEstateId(request.getEstateId());

        DataResult<List<HouseTypeImgPo>> result = new DataResult<>();
        result= estateDubboService.getHouseTypeImg(getHouseTypeImgReguest);
        return ConvertUtils.HouseTypeImgPoPosToHouseTypeImgViews(result, request);
    }

    public  PagingResult<HouseTypeImageGroupView> queryHouseTypeImageGroupList(QueryHouseTypeImageListRequest request){
        PagingResult<HouseTypeImgView> houseTypeImgViewPagingResult= queryHouseTypeImageList(request);
        if(houseTypeImgViewPagingResult.getResultNo()==0){

            List<HouseTypeImageGroupView> houseTypeImageGroupViews=new ArrayList<>();
            Map<String, List<HouseTypeImgView>> stringListMap= houseTypeImgViewPagingResult.getData().stream().collect(Collectors.groupingBy(HouseTypeImgView::getHouseTypeName));
            stringListMap.forEach((String key, List<HouseTypeImgView> values) ->
            {
                HouseTypeImageGroupView houseTypeImageGroupView=new HouseTypeImageGroupView();
                houseTypeImageGroupView.setHouseTypeName(key);
                houseTypeImageGroupViews.add(houseTypeImageGroupView);
            });

            return PagingResult.Success(houseTypeImageGroupViews);
        }
        else{
            return PagingResult.Fail(houseTypeImgViewPagingResult);
        }
    }

    public DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(@RequestBody GetHouseTypeImgByIdRequest request){
        DataResult<List<EstateHouseTypeImgPo>> result = new DataResult<>();
        result= houseDubboService.getHouseTypeImgById(request);
        return result;
    }
}

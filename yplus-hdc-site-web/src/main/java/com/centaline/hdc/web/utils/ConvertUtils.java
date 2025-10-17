package com.centaline.hdc.web.utils;

import com.centaline.hdc.entity.po.baseInfo.*;
import com.centaline.hdc.entity.po.estate.EstateAddressPo;
import com.centaline.hdc.entity.vo.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.estateFrame.QueryHouseTypeImageListRequest;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.estate.EstatePeerCompanyEstatePo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class ConvertUtils {
    @FunctionalInterface
    private interface Function<J, K> {
        K nextFunction(J j);
    }

    private static <T, K,J> PagingResult<K> DataResultPageInfoToPagingResult(DataResult<PageInfo<T>> dataResult, Function<J, K> callbackFunction) {
        if (dataResult != null) {
            PagingResult<K> pagingResult = new PagingResult<>();
            pagingResult.setResultNo(dataResult.getResultNo());
            pagingResult.setMessage(dataResult.getMessage());
            List<K> ks = new ArrayList<>();

            if(dataResult.getResult()!=null){
                PageInfo<T> pageInfo = dataResult.getResult();

                if (pageInfo != null) {
                    pagingResult.setTotalCount(Math.toIntExact(pageInfo.getTotal()));
                    List<T> ts = pageInfo.getList();
                    if (ts != null) {
                        for (T t : ts) {
                            if (t != null) {
                                K k=Convert(t,callbackFunction);
                                if(k!=null){
                                    ks.add(k);
                                }

                            }
                        }
                    }
                }
            }

            pagingResult.setData(ks);
            return pagingResult;
        }
        return null;
    }

    private static <T> PageInfo<T>  Convert(PageInfo<T> t) {
        PageInfo<T> pageInfo;
        if (t instanceof Map) {
            Map<String, Object> temp = (Map<String, Object>) t;
            ObjectMapper objectMapper = new ObjectMapper();//.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            pageInfo = objectMapper.convertValue(temp, PageInfo.class);
        } else {
            pageInfo = t;
        }
        return pageInfo;
    }

    private static <T,K,J> K  Convert(T t,Function<J, K> callbackFunction) {
        K k;
        if (t instanceof LinkedHashMap) {
            k = callbackFunction.nextFunction((J) t);
        } else {
            ObjectMapper objectMapper = new ObjectMapper();
                   // .setTimeZone(TimeZone.getTimeZone("GMT+8"));
            LinkedHashMap linkedHashMap = objectMapper.convertValue(t, LinkedHashMap.class);
            k = callbackFunction.nextFunction((J) linkedHashMap);
        }
        return k;
    }

    private static <T, K,J> PagingResult<K> DataResultListToPagingResult(DataResult<List<T>> dataResult, Function<J, K> callbackFunction) {
        if (dataResult != null) {
            PagingResult<K> pagingResult = new PagingResult<>();
            pagingResult.setResultNo(dataResult.getResultNo());
            pagingResult.setMessage(dataResult.getMessage());
            List<K> ks = new ArrayList<>();

            if(dataResult.getResult()!=null){

                List<T> ts = dataResult.getResult();
                if (ts != null) {
                    for (T t : ts) {
                        if (t != null) {
                            K k=Convert(t,callbackFunction);
                            if(k!=null){
                                ks.add(k);
                            }
                        }
                    }
                }
            }
            pagingResult.setData(ks);
            return pagingResult;
        }
        return null;
    }

    private static <T, K,J> DataResult<K> DataResultObjectToPagingResult(DataResult<T> dataResult, Function<J, K> callbackFunction) {
        if (dataResult != null) {
            DataResult<K> dataResultReturn=new DataResult<>();
            dataResultReturn.setResultNo(dataResult.getResultNo());
            dataResultReturn.setMessage(dataResult.getMessage());

            if(dataResult.getResult()!=null){
                T t = dataResult.getResult();
                K k=Convert(t,callbackFunction);
                dataResultReturn.setResult(k);
            }

            return dataResultReturn;
        }
        return null;
    }

    private static <T, K> PagingResult<K> PagingResultToPagingResult(PagingResult<T> pagingResult, Function<T,K> callbackFunction) {
        if (pagingResult != null) {
            PagingResult<K> pagingResultReturn=new PagingResult<>();
            pagingResultReturn.setResultNo(pagingResult.getResultNo());
            pagingResultReturn.setTotalCount(pagingResult.getTotalCount());
            pagingResultReturn.setMessage(pagingResult.getMessage());
            List<K> ks = new ArrayList<>();
            List<T> ts = pagingResult.getData();
            if(ts!=null){
                for (T t : ts) {
                    if (t != null) {
                        K k=Convert(t,callbackFunction);
                        if(k!=null){
                            ks.add(k);
                        }

                    }
                }
            }
            pagingResultReturn.setData(ks);
            return pagingResultReturn;
        }
        return null;
    }

    public static PagingResult<CommunityInfoView> EstatePosToCommunityInfoViews(DataResult<PageInfo<EstatePo>> dataResult) {
        Function<LinkedHashMap, CommunityInfoView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            EstatePo model=objectMapper.convertValue(hashmap,EstatePo.class);

            CommunityInfoView view = new CommunityInfoView();
            view.setEstateID(model.getEstateID());
            view.setEstateName(model.getEstateName());
            view.setDistrictName(model.getDistrictName());

            view.setDetailAddress(model.getDetailAddress());
            view.setPropertyUsage(model.getPropertyUsagesStr());
            view.setBuildingNum(model.getBuildingNum());
            view.setRoomNum(model.getHouseNum());
            view.setIsLock(BoolToCString(model.getIsLock()));
            view.setPropertyNumber(model.getPropertyNumber());
            view.setImgNum(model.getImgNum());
            view.setType(model.getIsNewEstate()!=null&& model.getIsNewEstate()?"一手":"二手");
            view.setBusinessZoneName(model.getZoneName());
            view.setBusinessDistrictName(model.getBusinessDistrictName());
            view.setEstateSchoolNum(model.getSchoolIds()==null?0: model.getSchoolIds().size());
            view.setCompleteYear(model.getCompletedYear());
            view.setEstateNum(model.getEstateNum());
            view.setHouseNum(model.getHouseNum());
            view.setCreateTime(model.getCreateTime());
            view.setUpdateTime(model.getUpdateTime());
            view.setDistrictID(model.getDistrictID());
            view.setBusinessDistrictID(model.getBusinessDistrictID());
            view.setUpdateUserName(model.getUpdateUserName());
            view.setHouseTypeImgNum(model.getHouseTypeImgNum());
            view.setGscopeName(model.getGscopeName());
            view.setGscopeID(model.getGscopeID());
            view.setCityName(model.getCityName());
            view.setEstateCode(model.getEstateCode());

            view.setOfficeDistrictName(model.getOfficeDistrictName());
            view.setOfficeZoneName(model.getOfficeZoneName());
            view.setShopDistrictName(model.getShopDistrictName());
            view.setShopZoneName(model.getShopZoneName());
            view.setCertName(model.getCertName());

            view.setMarketLevel(model.getMarketLevel()==null?"":(model.getMarketLevel()==2?"一手":"二手"));
            view.setParentEstateName(model.getParentEstateName());
            view.setParentEstateID(model.getParentEstateID());
            return view;
        };
        PagingResult<CommunityInfoView> pagingResult = DataResultPageInfoToPagingResult(dataResult, callbackFunction);
        return pagingResult;
    }

    public static PagingResult<DistrictView> DistrictPosToDistrictViews(DataResult<PageInfo<DistrictPo>> dataResult){

        Function<LinkedHashMap, DistrictView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            DistrictPo model=objectMapper.convertValue(hashmap,DistrictPo.class);

            DistrictView view = new DistrictView();
            view.setDistrictID(model.getDistrictID());
            view.setDistrictName(model.getDistrictName());
            return view;
        };
        return DataResultPageInfoToPagingResult(dataResult, callbackFunction);
    }

    public static  PagingResult<CityView>  CityPosToCityViews(DataResult<List<CityPo>> dataResult){

        Function<LinkedHashMap, CityView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            CityPo model=objectMapper.convertValue(hashmap,CityPo.class);

            CityView view = new CityView();
            view.setCityID(model.getCityID());
            view.setCityName(model.getCityName());
            return view;
        };
        return DataResultListToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<BusinessZoneView> BusinessZonePosToBusinessZoneViews(DataResult<PageInfo<BusinessZonePo>> dataResult){

        Function<LinkedHashMap, BusinessZoneView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            BusinessZonePo model=objectMapper.convertValue(hashmap,BusinessZonePo.class);

            BusinessZoneView view = new BusinessZoneView();
            view.setZoneID(model.getZoneID());
            view.setZoneName(model.getZoneName());
            return view;
        };
        return DataResultPageInfoToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<DistrictView> BusinessDistrictPosToDistrictViews(DataResult<PageInfo<BusinessDistrictPo>> dataResult){

        Function<LinkedHashMap, DistrictView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            BusinessDistrictPo model=objectMapper.convertValue(hashmap,BusinessDistrictPo.class);

            DistrictView view = new DistrictView();
            view.setDistrictID(model.getBusinessDistrictID());
            view.setDistrictName(model.getBusinessDistrictName());
            return view;
        };
        return DataResultPageInfoToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<GscopeView> GscopePosToGscopeViews(DataResult<PageInfo<GscopePo>> dataResult){

        Function<LinkedHashMap, GscopeView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            GscopePo model=objectMapper.convertValue(hashmap,GscopePo.class);

            GscopeView view = new GscopeView();
            view.setGscopeID(model.getGscopeID());
            view.setGscopeName(model.getGscopeName());
            return view;
        };
        return DataResultPageInfoToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<EnumItemView> EnumItemPosToPropertyUsageViews(DataResult<List<EnumItemPo>> dataResult){
        Function<LinkedHashMap, EnumItemView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            EnumItemPo model=objectMapper.convertValue(hashmap,EnumItemPo.class);

            EnumItemView view = new EnumItemView();
            view.setEnumItemID(model.getItemID());
            view.setEnumItemName(model.getItemName());
            return view;
        };
        return DataResultListToPagingResult(dataResult, callbackFunction);
    }



    public static DataResult<EstateFrameDetailView>  EstatePoToCommunityDetailView(DataResult<EstatePo> dataResult){
        Function<LinkedHashMap, EstateFrameDetailView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            EstatePo model=objectMapper.convertValue(hashmap,EstatePo.class);

            EstateFrameDetailView view = new EstateFrameDetailView();
            view.setEstateID(model.getEstateID());
            view.setEstateName(model.getEstateName());
            view.setCertName(model.getCertName());
            view.setDistrictName(model.getDistrictName());
            view.setCompleteYear(model.getCompletedYear());


            view.setEstateCode(model.getEstateCode());
            view.setEstateAlias(model.getEstateAlias());
            view.setCompleteYear(model.getCompletedYear());
            view.setDetailAddress(model.getDetailAddress());
            view.setLandNumber(model.getLandNumber());

            view.setCityID(model.getCityID());

            //行政区
            view.setDistrictID(model.getDistrictID());
            view.setDistrictName(model.getDistrictName());
            //板块
            view.setGscopeID(model.getGscopeID());
            view.setGscopeName(model.getGscopeName());

            //城区
            view.setBusinessDistrictID(model.getBusinessDistrictID());
            view.setBusinessDistrictName(model.getBusinessDistrictName());
            //片区
            view.setZoneID(model.getZoneID());
            view.setZoneName(model.getZoneName());




            view.setShopDistrictID(model.getShopDistrictID());
            view.setShopDistrictName(model.getShopDistrictName());
            view.setShopZoneID(model.getShopZoneID());
            view.setShopZoneName(model.getShopZoneName());

            view.setOfficeDistrictID(model.getOfficeDistrictID());
            view.setOfficeDistrictName(model.getOfficeDistrictName());
            view.setOfficeZoneID(model.getOfficeZoneID());
            view.setOfficeZoneName(model.getOfficeZoneName());

            //老字段
            view.setWebDistrictID(model.getBusinessDistrictID());

            view.setPropertyUsageObjects(model.getPropertyUsages());
            view.setParentEstateID(model.getParentEstateID());
            view.setIsLock(BoolToCheckBoxString(model.getIsLock()) );
            view.setIsHouseTypeImgLock(BoolToCheckBoxString(model.getIsHouseTypeImgLock()) );
            view.setIsEstateImgLock(BoolToCheckBoxString(model.getIsEstateImgLock()) );
            view.setIsOnlyRent(BoolToCheckBoxString(model.getIsOnlyRent()) );
            view.setShowInWeb(BoolToCheckBoxString(model.getShowInWeb()) );
            view.setIsLuxurious(BoolToCheckBoxString(model.getIsLuxurious()) );
            //view.setCbx6(BoolToCheckBoxString(model.getNoPublic()) );
            view.setDistrictType(model.getDistrictType());
/*            view.setSinaName(EstatePeerCompanyEstateToString(model.getEstatePeerCompanyEstates(),"新浪"));
            view.setSofangName(EstatePeerCompanyEstateToString(model.getEstatePeerCompanyEstates(),"搜房"));
            view.setAnjukeName(EstatePeerCompanyEstateToString(model.getEstatePeerCompanyEstates(),"安居客"));*/
            view.setStreetID(model.getStreetID());
            view.setStreetName(model.getStreetName());


            List<EstateFrameDetailView.portConfiguration> portConfigurationlist=new ArrayList<>();
            String estateExpert="";
            if(model.getEstatePeerCompanyEstates()!=null){
                for (EstatePeerCompanyEstatePo estatePeerCompanyEstatePo : model.getEstatePeerCompanyEstates()){
                    if("链家".equals(estatePeerCompanyEstatePo.getItemName())){
                        estateExpert=estatePeerCompanyEstatePo.getPeerEstate();
                    }
                    else {
                        EstateFrameDetailView.portConfiguration portConfiguration=new EstateFrameDetailView.portConfiguration();
                        portConfiguration.setId(estatePeerCompanyEstatePo.getEnumItemID());
                        portConfiguration.setValue(estatePeerCompanyEstatePo.getPeerEstate());
                        portConfigurationlist.add(portConfiguration);
                    }
                }
            }
            view.setPortConfigurationlist(portConfigurationlist);
            view.setWebEstateName(model.getEstateWebName());
            view.setRoomNoRule(model.getRoomNoRule());
            view.setAvgPrice(model.getAvgPrice());
            view.setEstateExpert(estateExpert);
            view.setSubEstateIds(model.getSubEstateInfo()==null?null:model.getSubEstateInfo().stream().map(t->t.estateID).collect(Collectors.toList()));
            view.setSubEstateInfo(model.getSubEstateInfo());
            view.setFloorHeightType(model.getFloorHeightType());


            view.setParentEstateID(model.getParentEstateID());

            view.setLockFlag(model.getLockFlag());
            view.setMarketLevel(model.getMarketLevel());
            view.setLongitudes(model.getLongitudes());
            view.setLatitudes(model.getLatitudes());
/*            List<EstateAddressPo> estateAddressPos=new ArrayList<>();
            EstateAddressPo estateAddressPo1=new EstateAddressPo();
            estateAddressPo1.ID=1;
            estateAddressPo1.estateID=22367;
            estateAddressPo1.addressID=1;
            estateAddressPo1.address="测试地址1";
            estateAddressPos.add(estateAddressPo1);
            EstateAddressPo estateAddressPo2=new EstateAddressPo();
            estateAddressPo2.ID=2;
            estateAddressPo2.estateID=22367;
            estateAddressPo2.addressID=2;
            estateAddressPo2.address="测试地址2";
            estateAddressPos.add(estateAddressPo2);*/

            view.setDetailAddressList(model.getDetailAddressList());
            return view;
        };
        return DataResultObjectToPagingResult(dataResult, callbackFunction);
    }

    public static String EstatePeerCompanyEstateToString(List<EstatePeerCompanyEstatePo> estatePeerCompanyEstatePos,String name) {
        String str = "";
        if (estatePeerCompanyEstatePos != null) {
            EstatePeerCompanyEstatePo estatePeerCompanyEstatePo = estatePeerCompanyEstatePos.stream().filter(t -> Objects.equals(t.getItemName(), name)).findFirst().orElse(null);
            if (estatePeerCompanyEstatePo != null) {
                str = estatePeerCompanyEstatePo.getPeerEstate();
            }
        }
        return str;
    }

    public static PagingResult<EstateFrameBuildingInfoView> BuildingPosToEstateFrameBuildingInfoViews(DataResult<PageInfo<BuildingPo>> dataResult){
        Function<LinkedHashMap, EstateFrameBuildingInfoView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            BuildingPo model=objectMapper.convertValue(hashmap,BuildingPo.class);

            EstateFrameBuildingInfoView view = new EstateFrameBuildingInfoView();
            view.setBuildingID(model.getBuildingID());
            view.setBuildingName(model.getBuildingName());
            view.setPropertyUsage(model.getPropertyUsagesStr());
            view.setStartFloor(model.getStartFloor());
            view.setEstateBusinessType(model.getEstateBusinessTypeStr());
            view.setTotalFloors(model.getTotalFloors());
            view.setElevatorNumber(model.getElevatorNumber()==null?0:model.getElevatorNumber());
            view.setElevatorRoomNumber(model.getElevatorRoomNumber()==null?0:model.getElevatorRoomNumber());
            view.setCompleteYear(model.getCompleteYear());
            view.setStairTypeName(model.getStairTypeName());
            view.setDenyAdd(BoolToCString(model.getDenyAdd()) );
            view.setDenyDelete(BoolToCString(model.getDenyDelete()));
            view.setRoomNumber(model.getRoomNumber()==null?0: model.getRoomNumber());
            view.setPropertyUsage(model.getPropertyUsagesStr());
            view.setBuildingTypeName(model.getBuildingTypeName());
            view.setCertName(model.getCertName());
            return view;
        };
        return DataResultPageInfoToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<BuildingFloorInfoView> BuildingFloorPosToBuildingFloorInfoViews(DataResult<List<BuildingFloorPo>> dataResult) {
        Function<LinkedHashMap, BuildingFloorInfoView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            BuildingFloorPo model = objectMapper.convertValue(hashmap, BuildingFloorPo.class);

            BuildingFloorInfoView view = new BuildingFloorInfoView();
            view.setFloorID(model.getFloorID());
            view.setFloor(model.getFloorName());
            view.setPropertyUsage(model.getPropertyUsageStr());
            view.setFloorDESC(model.getFloorDESC());
            view.setNoPublic(model.getNoPublic()!=null&& model.getNoPublic() ? "是" : "否");
            view.setIsOnlyRent(model.getIsOnlyRent()!=null&& model.getIsOnlyRent() ? "是" : "否");
            view.setRoomNoRule(model.getRoomNoRuleStr());
            view.setFloorName(model.getFloorName());
            view.setEstateBusinessTypeStr(model.getEstateBusinessTypeStr());
            view.setSearchFloor(model.getSearchFloor());
            view.setSearchFloorName(model.getSearchFloorName());
            return view;
        };
        return DataResultListToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<RoomInfoView>  HousePosToRoomInfoViews(DataResult<PageInfo<HousePo>> dataResult){
        Function<LinkedHashMap, RoomInfoView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            HousePo model=objectMapper.convertValue(hashmap,HousePo.class);

            RoomInfoView view = new RoomInfoView();
            view.setRoomNo(model.getRoomNo());
            view.setRoomCode(model.getHouseID());
            view.setBuildingArea(model.getBuildingArea());
            view.setHouseRightName(model.getHouseRightName());
            view.setHouseType((model.getRoomNumber()==null?0:model.getRoomNumber())
                    +"-"+(model.getHallNumber()==null?0: model.getHallNumber())
                    +"-"+(model.getToiletNumber()==null?0:model.getToiletNumber())
                    +"-"+(model.getBalconyNumber()==null?0:model.getBalconyNumber())
                    );
            view.setIsLock((model.getIsLock()!=null&& model.getIsLock()) ? "是" : "否");
            view.setFloor(model.getFloor());
            view.setIsHouseTypeImgLinked(model.getIsHouseTypeImgLinked());
            return view;
        };
        return DataResultPageInfoToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<RoomInfoView>  HousePoListToRoomInfoViews(DataResult<List<HousePo>> dataResult){
        Function<LinkedHashMap, RoomInfoView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            HousePo model=objectMapper.convertValue(hashmap,HousePo.class);

            RoomInfoView view = new RoomInfoView();
            view.setRoomNo(model.getRoomNo());
            view.setRoomCode(model.getHouseID());
            view.setBuildingArea(model.getBuildingArea());
            view.setHouseRightName(model.getHouseRightName());
            view.setHouseType((model.getRoomNumber()==null?0:model.getRoomNumber())
                    +"-"+(model.getHallNumber()==null?0: model.getHallNumber())
                    +"-"+(model.getToiletNumber()==null?0:model.getToiletNumber())
                    +"-"+(model.getBalconyNumber()==null?0:model.getBalconyNumber())
                    );
            view.setIsLock((model.getIsLock()!=null&& model.getIsLock()) ? "是" : "否");
            view.setFloor(model.getFloor());
            view.setIsHouseTypeImgLinked(model.getIsHouseTypeImgLinked());
            view.setAplusID(model.getAplusID());
            view.setHouseCode(model.getHouseCode());
            return view;
        };
        return DataResultListToPagingResult(dataResult, callbackFunction);
    }



    public static DataResult<RoomDetailView>  HousePoToRoomDetailView(DataResult<HousePo> dataResult){
        Function<LinkedHashMap, RoomDetailView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            HousePo model=objectMapper.convertValue(hashmap,HousePo.class);

            RoomDetailView view = new RoomDetailView();
            view.setRoomCode(model.getHouseID());
            view.setRoomNo(model.getRoomNo());
            view.setBuildingID(model.getBuildingID());
            view.setFloor(model.getFloor());
            view.setBuildingArea(model.getBuildingArea());
            view.setActualArea(model.getActualArea());
            view.setHouseRightName(model.getHouseRightName());
            view.setRoomNumber(model.getRoomNumber());
            view.setBalconyNumber(model.getBalconyNumber());
            view.setHallNumber(model.getHallNumber());
            view.setToiletNumber(model.getToiletNumber());
            view.setIsDuplexHouse(BoolToCheckBoxString(model.getIsDuplexHouse()) );
            view.setIsNewHouse(BoolToCheckBoxString(model.getIsNewHouse()));
            view.setIsSpecialRoomNo(BoolToCheckBoxString(model.getIsSpecialRoomNo()));
            view.setIsLock(BoolToCheckBoxString(model.getIsLock()));
            view.setDirection(model.getDirection());
            view.setIsNotUpdateRoomNo(model.getIsNotUpdateRoomNo());
            view.setKitchenNumber(model.getKitchenNumber());
            view.setNoPublicRent(BoolToCheckBoxString(model.getNoPublicRent()));
            view.setNoPublicSale(BoolToCheckBoxString(model.getNoPublicSale()));
            return view;
        };
        return DataResultObjectToPagingResult(dataResult, callbackFunction);
    }



    public static DataResult<EstateFrameBuildingDetailView> BuildingPoToEstateFrameBuildingDetailView(DataResult<BuildingPo> dataResult){
        Function<LinkedHashMap, EstateFrameBuildingDetailView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            BuildingPo model=objectMapper.convertValue(hashmap,BuildingPo.class);

            EstateFrameBuildingDetailView view = new EstateFrameBuildingDetailView();
            view.setEstateID(model.getEstateID());
            view.setBuildingName(model.getBuildingName());
            view.setCertName(model.getCertName());
            view.setStartFloor(model.getStartFloor());
            view.setTotalFloors(model.getTotalFloors());
            view.setCompleteYear(model.getCompleteYear());
            view.setRoomNoRule(model.getRoomNoRule());
            view.setAddress(model.getUplinkInfo()==null?"": model.getUplinkInfo().getAddress());
            view.setRoomCount(model.getRoomNumber());
            view.setCbxDenyAdd(BoolToCheckBoxString( model.getDenyAdd()));
            view.setCbxDenyDelete(BoolToCheckBoxString( model.getDenyDelete()));
            view.setStairType(model.getStairType());
            view.setBuildingType(model.getBuildingType()==null?null:model.getBuildingType().toString());
            view.setElevatorNumber(model.getElevatorNumber());
            view.setElevatorRoomNumber(model.getElevatorRoomNumber());
            view.setNoPublicRent(BoolToCheckBoxString( model.getNoPublicRent()));
            view.setNoPublicSale(BoolToCheckBoxString( model.getNoPublicSale()));
            return view;
        };
        return DataResultObjectToPagingResult(dataResult, callbackFunction);
    }

    public static DataResult<BuildingFloorPo> BuildingFloorPoToBuildingFloorDetailView(DataResult<BuildingFloorPo> dataResult){
        Function<LinkedHashMap, BuildingFloorPo> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            BuildingFloorPo model=objectMapper.convertValue(hashmap,BuildingFloorPo.class);
            return model;
        };
        return DataResultObjectToPagingResult(dataResult, callbackFunction);
    }

    public static PagingResult<EnumItemPo> EnumItemPosToEnumItemPos(DataResult<List<EnumItemPo>> dataResult){
        Function<LinkedHashMap, EnumItemPo> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            EnumItemPo model=objectMapper.convertValue(hashmap,EnumItemPo.class);
            return model;
        };
        return DataResultListToPagingResult(dataResult, callbackFunction);

    }


    private static String PropertyUsagesToString(List<EnumItemPo> enumItemPos) {
        String str = "";
        if(enumItemPos!=null){
            for (EnumItemPo enumItemPo : enumItemPos) {
                str = enumItemPo.itemName + "/";
            }
            str = str.substring(0, str.length() - 1);
        }

        return str;
    }

    public static Integer SetNull(Integer a){
        if(a==-1){
            return null;
        }
        else {
            return  a;
        }
    }

    public static Date SetNull(Date a){
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(a);
        int year = calendar.get(Calendar.YEAR);
        if(year==1900){
            return null;
        }
        else {
            return  a;
        }
    }

    public static List<Integer> SetNull(List<Integer> arr){
        if(arr.size()==0){
            List<Integer> r=new ArrayList<>();
            r.add(-1);
            return r;
        }
        else{
            return arr;
        }
    }

    public static BigDecimal SetNull(BigDecimal a){
        if(a.equals(BigDecimal.valueOf(-1))){
            return null;
        }
        else {
            return  a;
        }
    }

    public static Boolean StringToBool(String str){
        if(str==null){
            return null;
        }
        if(str.equals("on")){
            return  true;
        }
        else {
            return false;
        }
    }

    public static Integer StringToBoolInt(String str){
        if(str==null){
            return null;
        }
        if(str.equals("on")){
            return  1;
        }
        else {
            return 0;
        }
    }

    public static String BoolToString(Boolean state){
        if(state==null){
            return null;
        }
        if(state){
            return  "true";
        }
        else {
            return "false";
        }
    }

    public static String BoolToCheckBoxString(Boolean state){
        if(state==null){
            return "";
        }
        if(state){
            return  "checked";
        }
        else {
            return "";
        }
    }

    public static String BoolToCString(Boolean state){
        if(state==null){
            return null;
        }
        if(state){
            return  "是";
        }
        else {
            return "否";
        }
    }


    public static List<EstatePeerCompanyEstatePo> toEstatePeerCompanyEstatePos(List<EnumItemPo> enumItemPosPortConfiguration, List<EnumItemPo> enumItemPosPeerCompanyEstate, List<EstateFrameDetailView.portConfiguration> portConfigurationlist, String estateExpert) {
        List<EstatePeerCompanyEstatePo> estatePeerCompanyEstatePos = new ArrayList<>();

        if(portConfigurationlist!=null){
            for (EstateFrameDetailView.portConfiguration portConfiguration : portConfigurationlist){
                EnumItemPo enumItemPo=  enumItemPosPortConfiguration.stream().filter(t-> t.getItemID().equals(portConfiguration.getId())).findFirst().orElse(null);
                if(enumItemPo!=null){
                    EstatePeerCompanyEstatePo estatePo1 = new EstatePeerCompanyEstatePo();
                    estatePo1.setEnumItemID(enumItemPo.getItemID());
                    estatePo1.setPeerEstate(portConfiguration.getValue());
                    estatePo1.setItemName(enumItemPo.getItemName());
                    estatePeerCompanyEstatePos.add(estatePo1);
                }
            }
        }

/*        if(sinaName!=null){
            EnumItemPo enumItemPo=  enumItemPosPortConfiguration.stream().filter(t-> Objects.equals(t.getItemName(), "新浪")).findFirst().orElse(null);
            if(enumItemPo!=null){
                EstatePeerCompanyEstatePo estatePo1 = new EstatePeerCompanyEstatePo();
                estatePo1.setEnumItemID(enumItemPo.getItemID());
                estatePo1.setPeerEstate(sinaName);
                estatePeerCompanyEstatePos.add(estatePo1);
            }

        }

        if(sofangName!=null){
            EnumItemPo enumItemPo=  enumItemPosPortConfiguration.stream().filter(t-> Objects.equals(t.getItemName(), "搜房")).findFirst().orElse(null);
            if(enumItemPo!=null) {
                EstatePeerCompanyEstatePo estatePo2 = new EstatePeerCompanyEstatePo();
                estatePo2.setEnumItemID(enumItemPo.getItemID());
                estatePo2.setPeerEstate(sofangName);
                estatePeerCompanyEstatePos.add(estatePo2);
            }
        }

        if(anjukeName!=null){
            EnumItemPo enumItemPo=  enumItemPosPortConfiguration.stream().filter(t-> Objects.equals(t.getItemName(), "安居客")).findFirst().orElse(null);
            if(enumItemPo!=null) {
                EstatePeerCompanyEstatePo estatePo3 = new EstatePeerCompanyEstatePo();
                estatePo3.setEnumItemID(enumItemPo.getItemID());
                estatePo3.setPeerEstate(anjukeName);
                estatePeerCompanyEstatePos.add(estatePo3);
            }
        }*/

        if(estateExpert!=null){
            EnumItemPo enumItemPo=  enumItemPosPeerCompanyEstate.stream().filter(t-> Objects.equals(t.getItemName(), "链家")).findFirst().orElse(null);
            if(enumItemPo!=null) {
                EstatePeerCompanyEstatePo estatePo4 = new EstatePeerCompanyEstatePo();
                estatePo4.setEnumItemID(enumItemPo.getItemID());
                estatePo4.setPeerEstate(estateExpert);
                estatePo4.setItemName(enumItemPo.getItemName());
                estatePeerCompanyEstatePos.add(estatePo4);
            }
        }

        return estatePeerCompanyEstatePos;
    }


    public static PagingResult<HouseTypeImgView> HouseTypeImgPoPosToHouseTypeImgViews(DataResult<List<HouseTypeImgPo>> dataResult, QueryHouseTypeImageListRequest request ) {
        Function<LinkedHashMap, HouseTypeImgView> callbackFunction = (hashmap) -> {
            ObjectMapper objectMapper = new ObjectMapper();
            HouseTypeImgPo model = objectMapper.convertValue(hashmap, HouseTypeImgPo.class);

            if(request.getRoomtype()!=null&& !Objects.equals(request.getRoomtype(), "-1") && Integer.parseInt(request.getRoomtype())!=model.getRoomNumber()){
                return null;
            }

            if(request.getHouseTypeName()!=null&& !Objects.equals(request.getHouseTypeName(), "-1") && !Objects.equals(request.getHouseTypeName(), model.getHouseTypeName())){
                return null;
            }

            HouseTypeImgView view = new HouseTypeImgView();
            view.setImageUrl(model.getImgPath());
            view.setRoomNumber((model.getRoomNumber()==null?0:model.getRoomNumber())+"室"+(model.getToiletNumber()==null?0:model.getToiletNumber())+"卫"+(model.getHallNumber()==null?0:model.getHallNumber())+"厅"+(model.getBalconyNumber()==null?0:model.getBalconyNumber())+"阳台");
            view.setHouseTypeImgID(model.getHouseTypeImgID());
            view.setHouseTypeName(model.getHouseTypeName());
            return view;
        };
        return DataResultListToPagingResult(dataResult, callbackFunction);
    }

    public static Integer CheckInt(Integer i){
        if(i==null|| i==-1){
            return 0;
        }
        return i;
    }

    public static Integer CheckEditInt(Integer i){
        if(i!=null&& i==-1){
            return 0;
        }
        return i;
    }

    public static Integer CheckIntNull(Integer i){
        if(i==null|| i==-1){
            return null;
        }
        return i;
    }

    public static String CheckString(String i){
        if(i==null|| Objects.equals(i, "")){
            return null;
        }
        return i;
    }
}

package com.centaline.hdc.web.service;

import com.centaline.hdc.dubbo.impl.baseinfo.IBusinessDistrictDubboService;
import com.centaline.hdc.entity.dto.request.businessDistrict.GetBusinessDistrictByIdRequest;
import com.centaline.hdc.entity.dto.request.estate.*;
import com.centaline.hdc.entity.vo.CommunityInfoView;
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
import com.centaline.hdc.entity.dto.request.file.ImportEstateReguest;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.estate.EstatePeerCompanyEstatePo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.utils.ConvertUtils;
import com.centaline.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;


@Service
public class EstateFrameService {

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

    @DubboReference(interfaceClass = IBusinessDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessDistrictDubboService businessDistrictDubboService;

    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest) {
        queryCommunityInfoListRequest.setCityId(ConvertUtils.CheckIntNull(queryCommunityInfoListRequest.getCityId()));
        queryCommunityInfoListRequest.setDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getDistrictID()));
        queryCommunityInfoListRequest.setGscopeID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getGscopeID()));

        queryCommunityInfoListRequest.setBusinessDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getBusinessDistrictID()));
        queryCommunityInfoListRequest.setZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getZoneID()));
        queryCommunityInfoListRequest.setEstateName(ConvertUtils.CheckString(queryCommunityInfoListRequest.getEstateName()));

        queryCommunityInfoListRequest.setParentEstateID(ConvertUtils.CheckIntNull(queryCommunityInfoListRequest.getParentEstateID()));

        queryCommunityInfoListRequest.setOfficeDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getOfficeDistrictID()));
        queryCommunityInfoListRequest.setOfficeZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getOfficeZoneID()));
        queryCommunityInfoListRequest.setShopDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getShopDistrictID()));
        queryCommunityInfoListRequest.setShopZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getShopZoneID()));
        DataResult<PageInfo<EstatePo>> result = new DataResult<>();
        result = estateDubboService.searchEstate(queryCommunityInfoListRequest);
        return ConvertUtils.EstatePosToCommunityInfoViews(result);
    }


    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView view) {
        view.setDistrictType(ConvertUtils.CheckEditInt(view.getDistrictType()));
        view.setCityID(ConvertUtils.CheckEditInt(view.getCityID()));
        view.setZoneID(ConvertUtils.CheckEditInt(view.getZoneID()));
        view.setDistrictID(ConvertUtils.CheckEditInt(view.getDistrictID()));
        view.setEstateName(ConvertUtils.CheckString(view.getEstateName()));
        view.setGscopeID(ConvertUtils.CheckEditInt(view.getGscopeID()));
        view.setWebDistrictID(ConvertUtils.CheckEditInt(view.getWebDistrictID()));

        view.setOfficeDistrictID(ConvertUtils.CheckEditInt(view.getOfficeDistrictID()));
        view.setOfficeZoneID(ConvertUtils.CheckEditInt(view.getOfficeZoneID()));
        view.setShopDistrictID(ConvertUtils.CheckEditInt(view.getShopDistrictID()));
        view.setShopZoneID(ConvertUtils.CheckEditInt(view.getShopZoneID()));

        DataResult<Boolean> result = new DataResult<>();
        DataResult<List<EnumItemPo>> puEnumItemPosDataResult = dictionaryService.queryPropertyUsageEnumItemPos(view.getPropertyUsages());

        SearchEnumItemRequest searchEnumItemRequest = new SearchEnumItemRequest();
        searchEnumItemRequest.setIsShow(true);
        searchEnumItemRequest.setEnumName(StringConstants.PortConfiguration);
        PagingResult<EnumItemPo> portConfigurationEnumItemPosDataResult = dictionaryService.queryEnumItemPosNew(searchEnumItemRequest);

        SearchEnumItemRequest searchEnumItemRequest2 = new SearchEnumItemRequest();
        searchEnumItemRequest2.setIsShow(true);
        searchEnumItemRequest2.setEnumName(StringConstants.PeerCompanyEstate);
        PagingResult<EnumItemPo> peerCompanyEstateEnumItemPosDataResult = dictionaryService.queryEnumItemPosNew(searchEnumItemRequest2);
        if (puEnumItemPosDataResult.getResultNo() == 0 && portConfigurationEnumItemPosDataResult.getResultNo() == 0 && peerCompanyEstateEnumItemPosDataResult.getResultNo() == 0) {
            EstatePo estatePo = new EstatePo();
            if (view.getEstateID() != null && view.getEstateID() > 0) {
                DataResult<EstatePo> estatePoDataResult = new DataResult<>();
                GetEstateByIdRequest getEstateByIdRequest = new GetEstateByIdRequest();
                getEstateByIdRequest.setEstateId(view.getEstateID());
                estatePoDataResult = estateDubboService.getEstateById(getEstateByIdRequest);
                if (estatePoDataResult.getResultNo() == 0) {
                    estatePo = estatePoDataResult.getResult();
                } else {
                    return DataResult.Fail(estatePoDataResult.getResultNo(), estatePoDataResult.getMessage(), false);
                }
            }
            estatePo.setEstateID(view.getEstateID() == null ? estatePo.getEstateID() : view.getEstateID());
            estatePo.setEstateAlias(view.getEstateAlias() == null ? estatePo.getEstateAlias() : view.getEstateAlias());
            estatePo.setEstateName(view.getEstateName() == null ? estatePo.getEstateName() : view.getEstateName());
            estatePo.setPropertyUsages(puEnumItemPosDataResult.getResult() == null ? estatePo.getPropertyUsages() : puEnumItemPosDataResult.getResult());
            estatePo.setCompletedYear(view.getCompleteYear() == null ? estatePo.getCompletedYear() : view.getCompleteYear());
            estatePo.setDetailAddressList(view.getDetailAddressList()==null?estatePo.getDetailAddressList():view.getDetailAddressList());
            estatePo.setDetailAddress(view.getDetailAddress() == null ? estatePo.getDetailAddress() : view.getDetailAddress());
            estatePo.setLandNumber(view.getLandNumber() == null ? estatePo.getLandNumber() : view.getLandNumber());
            estatePo.setDistrictID(view.getDistrictID() == null ? estatePo.getDistrictID() : view.getDistrictID());
            estatePo.setZoneID(view.getZoneID() == null ? estatePo.getZoneID() : view.getZoneID());
            estatePo.setGscopeID(view.getGscopeID() == null ? estatePo.getGscopeID() : view.getGscopeID());
            estatePo.setCityID(view.getCityID() == null ? estatePo.getCityID() : view.getCityID());
            estatePo.setBusinessDistrictID(view.getWebDistrictID() == null ? estatePo.getBusinessDistrictID() : view.getWebDistrictID());
            estatePo.setStreetID(view.getStreetID() == null ? estatePo.getStreetID() : view.getStreetID());

            estatePo.setParentEstateID(view.getParentEstateID() == null ? estatePo.getParentEstateID() : ConvertUtils.SetNull(view.getParentEstateID()));

            estatePo.setIsBigEstate(view.getIsBigEstate() == null ? estatePo.getIsBigEstate() : view.getIsBigEstate());

            estatePo.setShopDistrictID(view.getShopDistrictID() == null ? estatePo.getShopDistrictID() : view.getShopDistrictID());
            estatePo.setShopZoneID(view.getShopZoneID() == null ? estatePo.getShopZoneID() : view.getShopZoneID());
            estatePo.setOfficeDistrictID(view.getOfficeDistrictID() == null ? estatePo.getOfficeDistrictID() : view.getOfficeDistrictID());
            estatePo.setOfficeZoneID(view.getOfficeZoneID() == null ? estatePo.getOfficeZoneID() : view.getOfficeZoneID());

            estatePo.setCompletedYear(view.getCompleteYear() == null ? estatePo.getCompletedYear() : ConvertUtils.SetNull(view.getCompleteYear()));
            estatePo.setCertName(view.getCertName() == null ? estatePo.getCertName() : view.getCertName());
            estatePo.setEstateWebName(view.getWebEstateName() == null ? estatePo.getEstateWebName() : view.getWebEstateName());


            estatePo.setAvgPrice(view.getAvgPrice() == null ? estatePo.getAvgPrice() : ConvertUtils.SetNull(view.getAvgPrice()));

            estatePo.setRoomNoRule(view.getRoomNoRule() == null ? estatePo.getRoomNoRule() : ConvertUtils.SetNull(view.getRoomNoRule()));

            estatePo.setIsLock(view.getIsLock() == null ? estatePo.getIsLock() : ConvertUtils.StringToBool(view.getIsLock()));
            estatePo.setIsHouseTypeImgLock(view.getIsHouseTypeImgLock() == null ? estatePo.getIsHouseTypeImgLock() : ConvertUtils.StringToBool(view.getIsHouseTypeImgLock()));
            estatePo.setIsEstateImgLock(view.getIsEstateImgLock() == null ? estatePo.getIsEstateImgLock() : ConvertUtils.StringToBool(view.getIsEstateImgLock()));
            estatePo.setIsOnlyRent(view.getIsOnlyRent() == null ? estatePo.getIsOnlyRent() : ConvertUtils.StringToBool(view.getIsOnlyRent()));
            estatePo.setShowInWeb(view.getShowInWeb() == null ? estatePo.getShowInWeb() : ConvertUtils.StringToBool(view.getShowInWeb()));
            estatePo.setIsLuxurious(view.getIsLuxurious()== null ? estatePo.getIsLuxurious() : ConvertUtils.StringToBool(view.getIsLuxurious()));
            //estatePo.setNoPublic(view.getCbx6()==null?estatePo.getNoPublic():ConvertUtils.StringToBool(view.getCbx6()));

            List<EstatePeerCompanyEstatePo> estatePeerCompanyEstatePos = ConvertUtils.toEstatePeerCompanyEstatePos(portConfigurationEnumItemPosDataResult.getData(), peerCompanyEstateEnumItemPosDataResult.getData(), view.getPortConfigurationlist(), view.getEstateExpert());
            estatePo.setEstatePeerCompanyEstates((view.getPortConfigurationlist() == null) ? estatePo.getEstatePeerCompanyEstates() : estatePeerCompanyEstatePos);
            estatePo.setDetailAddress(view.getDetailAddress() == null ? estatePo.getDetailAddress() : view.getDetailAddress());
            estatePo.setSubEstateIds(view.getSubEstateIds() == null ? estatePo.getSubEstateIds() : ConvertUtils.SetNull(view.getSubEstateIds()));
            estatePo.setOperationSource(view.getOperationSource());
            estatePo.setFloorHeightType(view.getFloorHeightType() == null ? estatePo.getFloorHeightType() : ConvertUtils.SetNull(view.getFloorHeightType()));
            estatePo.setDistrictType(view.getDistrictType() == null ? estatePo.getDistrictType() : view.getDistrictType());

            estatePo.setMarketLevel(view.getMarketLevel() == null ? estatePo.getMarketLevel() : view.getMarketLevel());
            estatePo.setLatitudes(view.getLatitudes()==null?estatePo.getLatitudes():view.getLatitudes());
            estatePo.setLongitudes(view.getLongitudes()==null?estatePo.getLongitudes():view.getLongitudes());


            if (view.getEstateID() != null && view.getEstateID() > 0) {
                EditEstateRequest request = new EditEstateRequest();
                request.setModel(estatePo);
                result = estateDubboService.editEstate(request);
            } else {
                AddEstateRequest request = new AddEstateRequest();
                request.setModel(estatePo);
                result = estateDubboService.addEstate(request);
            }
            if (result.getResultNo() == 0) {
                if (estatePo.getParentEstateID() != null&&estatePo.getParentEstateID() !=0) {
                    GetEstateByIdRequest getEstateByIdRequest = new GetEstateByIdRequest();
                    getEstateByIdRequest.setEstateId(estatePo.getParentEstateID());
                    DataResult<EstatePo> bigEstatePoDataResult = estateDubboService.getEstateById(getEstateByIdRequest);

                    if (bigEstatePoDataResult.getResultNo() == 0 && bigEstatePoDataResult.getResult() != null) {
                        EstatePo bigEstatePo = bigEstatePoDataResult.getResult();
                        String bigEstateDetailAddress = bigEstatePo.getDetailAddress();
                        if (bigEstateDetailAddress == null) {
                            bigEstateDetailAddress = "";
                        }
                        List<String> bigEstateDetailAddressList = Arrays.asList(bigEstateDetailAddress.split(","));
                        String estateDetailAddress = estatePo.getDetailAddress();
                        String d = bigEstateDetailAddressList.stream().filter(t -> Objects.equals(t, estateDetailAddress)).findFirst().orElse(null);
                        if (d == null) {
                            if (Objects.equals(bigEstateDetailAddress, "")) {
                                bigEstateDetailAddress = estateDetailAddress;
                            } else {
                                bigEstateDetailAddress = bigEstateDetailAddress + "," + estateDetailAddress;
                            }
                            bigEstatePo.setDetailAddress(bigEstateDetailAddress);
                            EditEstateRequest request = new EditEstateRequest();
                            request.setModel(bigEstatePo);
                            return estateDubboService.editEstate(request);
                        }
                    }
                }
            }

        } else {
            result = DataResult.Fail(puEnumItemPosDataResult.getResultNo(), puEnumItemPosDataResult.getMessage());
        }
        return result;
    }

    public DataResult<Boolean> deleteCommunity(DeleteEstateRequest request) {

        DataResult<Boolean> result = new DataResult<Boolean>();
        request.setOperationSource(StringConstants.EstateFrame);
        result = estateDubboService.deleteEstate(request);
        return result;
    }

    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(GetEstateByIdRequest request) {

        DataResult<EstatePo> result = new DataResult<>();

        result = estateDubboService.getEstateById(request);
        DataResult<EstateFrameDetailView> viewDataResult = ConvertUtils.EstatePoToCommunityDetailView(result);
        if (viewDataResult.getResultNo() == 0) {
            if (viewDataResult.getResult().getBusinessDistrictID() != null && viewDataResult.getResult().getBusinessDistrictID() != 0) {
                GetBusinessDistrictByIdRequest getBusinessDistrictByIdRequest = new GetBusinessDistrictByIdRequest();
                getBusinessDistrictByIdRequest.setBusinessDistrictId(viewDataResult.getResult().getBusinessDistrictID());
                DataResult<List<EnumItemPo>> enumItemPoDataResults = businessDistrictDubboService.selectDistrictTypes(getBusinessDistrictByIdRequest);
                if (enumItemPoDataResults.getResultNo() == 0) {
                    EnumItemPo enumItemPo = enumItemPoDataResults.getResult().stream().filter(t -> t.getItemID().equals(viewDataResult.getResult().getDistrictType())).findFirst().orElse(null);
                    if (enumItemPo != null) {
                        viewDataResult.getResult().setDistrictTypeName(enumItemPo.getItemName());
                    }
                }
            }
            if (viewDataResult.getResult().getParentEstateID() != null) {
                if (viewDataResult.getResult().getParentEstateID() != 0) {
                    request.setEstateId(viewDataResult.getResult().getParentEstateID());
                    DataResult<EstatePo> result2 = new DataResult<>();
                    result2 = estateDubboService.getEstateById(request);
                    DataResult<EstateFrameDetailView> viewDataResult2 = ConvertUtils.EstatePoToCommunityDetailView(result2);
                    if (viewDataResult2.getResultNo() == 0) {
                        viewDataResult.getResult().setCommunityName(viewDataResult2.getResult().getEstateName());
                    } else {
                        viewDataResult.getResult().setCommunityName("error");
                    }
                }
            }
        }
        return viewDataResult;
    }

    public DataResult<Boolean> transferEstate(TransferEstateRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = estateDubboService.transferEstate(request);
        return result;
    }

    public DataResult<Boolean> importEstate(ImportEstateReguest request) {
        DataResult<Boolean> result = new DataResult<>();
        CheckImportEstateReguest checkImportEstateReguest = new CheckImportEstateReguest();
        checkImportEstateReguest.setEstatePos(request == null ? null : request.getEstatePos());
        result = estateDubboService.checkImportEstate(checkImportEstateReguest);
        if (result.getResultNo() == 0) {
            DataResult<ImportEstateResult> importEstateResultDataResult = estateDubboService.importEstate(request);
            if (
                    importEstateResultDataResult.getResultNo() == 0 &&
                            importEstateResultDataResult.getResult() != null &&
                            importEstateResultDataResult.getResult().getOperateResult() != null &&
                            importEstateResultDataResult.getResult().getOperateResult().getResult()) {
                result = DataResult.Success(true);
            } else {
                result = DataResult.Fail(importEstateResultDataResult.getResultNo(), importEstateResultDataResult.getMessage(), false);
            }
        }
        return result;
    }
}

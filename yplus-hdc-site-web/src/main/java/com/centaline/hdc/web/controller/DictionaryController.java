package com.centaline.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.dubbo.impl.baseinfo.*;
import com.centaline.hdc.entity.dto.request.businessDistrict.*;
import com.centaline.hdc.entity.dto.request.businessZone.*;
import com.centaline.hdc.entity.dto.request.district.*;
import com.centaline.hdc.entity.dto.request.enumItem.*;
import com.centaline.hdc.entity.dto.request.gscope.*;
import com.centaline.hdc.entity.dto.request.line.*;
import com.centaline.hdc.entity.dto.request.officeDistrict.*;
import com.centaline.hdc.entity.dto.request.officeZone.*;
import com.centaline.hdc.entity.dto.request.shopDistrict.*;
import com.centaline.hdc.entity.dto.request.shopZone.*;
import com.centaline.hdc.entity.dto.request.station.*;
import com.centaline.hdc.entity.dto.request.store.*;
import com.centaline.hdc.entity.dto.request.street.SearchStreetRequest;
import com.centaline.hdc.entity.po.baseInfo.*;
import com.centaline.hdc.entity.vo.*;
import com.centaline.hdc.web.config.AppConfig;
import com.centaline.hdc.web.config.WebPageConfig;
import com.centaline.hdc.web.service.DictionaryService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.EnumPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Controller
@RequestMapping(value={ "dictionarymanage"})
public class DictionaryController {

    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IDistrictDubboService districtDubboService;

    @DubboReference(interfaceClass = IBusinessDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessDistrictDubboService businessDistrictDubboService;

    @DubboReference(interfaceClass = IBusinessZoneDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessZoneDubboService businessZoneDubboService;

    @DubboReference(interfaceClass = IGscopeDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IGscopeDubboService gscopeDubboService;

    @DubboReference(interfaceClass = IEnumDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEnumDubboService enumDubboService;

    @DubboReference(interfaceClass = IEnumItemDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEnumItemDubboService enumItemDubboService;

    @DubboReference(interfaceClass = IStationDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IStationDubboService stationDubboService;

    @DubboReference(interfaceClass = IStoreDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IStoreDubboService storeDubboService;

    @DubboReference(interfaceClass = ILineDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ILineDubboService lineDubboService;

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @DubboReference(interfaceClass = IOfficeDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IOfficeDistrictDubboService officeDistrictDubboService;

    @DubboReference(interfaceClass = IShopDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IShopDistrictDubboService shopDistrictDubboService;

    @DubboReference(interfaceClass = IShopZoneDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IShopZoneDubboService shopZoneDubboService;

    @DubboReference(interfaceClass = IOfficeZoneDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IOfficeZoneDubboService officeZoneDubboService;

    @DubboReference(interfaceClass = IStreetDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IStreetDubboService streetDubboService;


    @Resource
    private WebPageConfig webPageConfig;

    @Resource
    private AppConfig appConfig;

    @GetMapping("index")
    public String index(HttpServletRequest request, Model model) {
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.sys-dictionary.district.edit," +
                "hdc.sys-dictionary.district-type.edit," +
                "hdc.sys-dictionary.region.edit," +
                "hdc.sys-dictionary.shop-district.edit," +
                "hdc.sys-dictionary.shop-region.edit," +
                "hdc.sys-dictionary.office-district.edit," +
                "hdc.sys-dictionary.office-region.edit," +
                "hdc.sys-dictionary.centa-net-district.edit," +
                "hdc.sys-dictionary.geographical-plate.edit," +
                "hdc.sys-dictionary.geographical-route.edit," +
                "hdc.sys-dictionary.subway-station.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        String inCentaSpace = request.getParameter("inCentaSpace");
        model.addAttribute("inCentaSpace", inCentaSpace);
        model.addAttribute("keyBoxState", webPageConfig.keyBoxState);
        model.addAttribute("verifyPermissions", JSON.toJSON(dataResult.getResult()));
        model.addAttribute("cityShortEname",appConfig.getCityInfoName());
        return "dictionaryManage/index";
    }

    @PostMapping("district/getAllBusinessDistrict")
    @ResponseBody
    public DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(@RequestBody GetAllBusinessDistrictRequest request) {
        return businessDistrictDubboService.getAllBusinessDistrict(request);
    }

    @PostMapping("district/getAllDistrict")
    @ResponseBody
    public DataResult<List<DistrictPo>> getAllDistrict(@RequestBody GetAllDistrictRequest request) {
        return districtDubboService.getAllDistrict(request);
    }

    @PostMapping("district/searchDistrict")
    @ResponseBody
    public DataResult<PageInfo<DistrictPo>> searchDistrict(@RequestBody SearchDistrictRequest request) {
        return districtDubboService.searchDistrict(request);
    }

    @PostMapping("district/getDisInfoById")
    @ResponseBody
    public DataResult<DistrictPo> getDisInfoById(@RequestBody GetDistrictByIdRequest request) {
        return districtDubboService.getDistrictById(request);
    }

    @PostMapping("district/districtCheck")
    @ResponseBody
    public DataResult<Boolean> districtCheck(@RequestBody CheckDistrictNameRequest request) {
        return districtDubboService.checkDistrictName(request);
    }

    @PostMapping("district/deleteDistrictById")
    @ResponseBody
    public DataResult<Integer> deleteDistrictById(@RequestBody DeleteDistrictByIdRequest request) {
        return districtDubboService.deleteDistrictById(request);
    }

    @PostMapping("district/addDistrict")
    @ResponseBody
    public DataResult<Integer> addDistrict(@RequestBody AddDistrictRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return districtDubboService.addDistrict(request);
    }

    @PostMapping("district/updateDistrict")
    @ResponseBody
    public DataResult<Integer> updateDistrict(@RequestBody UpdateDistrictRequest request) {
        return districtDubboService.updateDistrict(request);
    }

    @PostMapping("regions/searchBusinessZone")
    @ResponseBody
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(@RequestBody SearchBusinessZoneRequest request) {
        return businessZoneDubboService.searchBusinessZone(request);
    }

    @PostMapping("regions/checkBusinessZoneName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessZoneName(@RequestBody CheckBusinessZoneNameRequest request) {
        return businessZoneDubboService.checkBusinessZoneName(request);
    }

    @PostMapping("regions/addBusinessZone")
    @ResponseBody
    public DataResult<Integer> addBusinessZone(@RequestBody AddBusinessZoneRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return businessZoneDubboService.addBusinessZone(request);
    }

    @PostMapping("regions/deleteBusinessZone")
    @ResponseBody
    public DataResult<Integer> deleteBusinessZone(@RequestBody DeleteBusinessZoneRequest request) {
        return businessZoneDubboService.deleteBusinessZone(request);
    }

    @PostMapping("regions/getBusinessZoneById")
    @ResponseBody
    public DataResult<BusinessZonePo> getBusinessZoneById(@RequestBody GetBusinessZoneByIdRequest request) {
        return businessZoneDubboService.getBusinessZoneById(request);
    }

    @PostMapping("regions/updateBusinessZone")
    @ResponseBody
    public DataResult<Integer> updateBusinessZone(@RequestBody UpdateBusinessZoneRequest request) {
        return businessZoneDubboService.updateBusinessZone(request);
    }

    @PostMapping("block/addGScope")
    @ResponseBody
    public DataResult<Integer> addGScope(@RequestBody AddGscopeRequest request) {
        return gscopeDubboService.addGscope(request);
    }

    @PostMapping("block/checkGScopeName")
    @ResponseBody
    public DataResult<Boolean> checkGScopeName(@RequestBody CheckGscopeNameRequest request) {
        return gscopeDubboService.checkGscopeName(request);
    }

    @PostMapping("block/deleteGScopeById")
    @ResponseBody
    public DataResult<Integer> deleteGScopeById(@RequestBody DeleteGscopeByIdRequest request) {
        return gscopeDubboService.deleteGscopeById(request);
    }

    @PostMapping("block/getGScopeById")
    @ResponseBody
    public DataResult<GscopePo> getGScopeById(@RequestBody GetGscopeByIdRequest request) {
        return gscopeDubboService.getGscopeById(request);
    }

    @PostMapping("block/searchGScope")
    @ResponseBody
    public DataResult<PageInfo<GscopePo>> searchGScope(@RequestBody SearchGscopeRequest request) {
        return gscopeDubboService.searchGscope(request);
    }

    @PostMapping("block/updateGScope")
    @ResponseBody
    public DataResult<Integer> updateGScope(@RequestBody UpdateGscopeRequest request) {
        return gscopeDubboService.updateGscope(request);
    }

    @PostMapping("block/getGScopeByDistrictId")
    @ResponseBody
    public DataResult<List<GscopePo>> getGScopeByDistrictId(@RequestBody GetGscopeByDistrictIdRequest request) {
        return gscopeDubboService.getGScopeByDistrictId(request);
    }

    @PostMapping("line/searchLine")
    @ResponseBody
    public DataResult<List<LinePo>> searchLine(@RequestBody SearchLineRequest request) {
        return lineDubboService.searchLine(request);
    }
    @PostMapping("line/searchLinePage")
    @ResponseBody
    public DataResult<PageInfo<LinePo>> searchLinePage(@RequestBody SearchLineRequest request) {
        return lineDubboService.searchLinePage(request);
    }

    @PostMapping("line/addLine")
    @ResponseBody
    public DataResult<Integer> addLine(@RequestBody AddLineRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return lineDubboService.addLine(request);
    }

    @PostMapping("line/batchDeleteLine")
    @ResponseBody
    public DataResult<Integer> batchDeleteLine(@RequestBody BatchDeleteLineRequest request) {
        return lineDubboService.batchDeleteLine(request);
    }

    @PostMapping("line/checkLineName")
    @ResponseBody
    public DataResult<Boolean> checkLineName(@RequestBody CheckLineNameRequest request) {
        return lineDubboService.checkLineName(request);
    }

    @PostMapping("line/getLineById")
    @ResponseBody
    public DataResult<LinePo> getLineById(@RequestBody GetLineByIdRequest request) {
        return lineDubboService.getLineById(request);
    }

    @PostMapping("line/updateLine")
    @ResponseBody
    public DataResult<Integer> updateLine(@RequestBody UpdateLineRequest request) {
        return lineDubboService.updateLine(request);
    }

    @PostMapping("station/searchStation")
    @ResponseBody
    public DataResult<PageInfo<StationPo>> searchStation(@RequestBody SearchStationRequest request) {
        return stationDubboService.searchStation(request);
    }

    @PostMapping("station/addStation")
    @ResponseBody
    public DataResult<Integer> addStation(@RequestBody AddStationRequest request) {
        return stationDubboService.addStation(request);
    }

    @PostMapping("station/batchDeleteStation")
    @ResponseBody
    public DataResult<Integer> batchDeleteStation(@RequestBody BatchDeleteStationRequest request) {
        return stationDubboService.batchDeleteStation(request);
    }

    @PostMapping("station/checkStationName")
    @ResponseBody
    public DataResult<Boolean> checkStationName(@RequestBody CheckStationNameRequest request) {
        return stationDubboService.checkStationName(request);
    }

    @PostMapping("station/getStationById")
    @ResponseBody
    public DataResult<StationPo> getStationById(@RequestBody GetStationByIdRequest request) {
        return stationDubboService.getStationById(request);
    }

    @PostMapping("station/updateStation")
    @ResponseBody
    public DataResult<Integer> updateStation(@RequestBody UpdateStationRequest request) {
        return stationDubboService.updateStation(request);
    }

    @PostMapping("store/searchStore")
    @ResponseBody
    public DataResult<PageInfo<StorePo>> searchStore(@RequestBody SearchStoreRequest request) {
        return storeDubboService.searchStore(request);
    }

    @PostMapping("store/addStore")
    @ResponseBody
    public DataResult<Integer> addStore(@RequestBody AddStoreRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return storeDubboService.addStore(request);
    }

    @PostMapping("store/deleteStore")
    @ResponseBody
    public DataResult<Integer> deleteStore(@RequestBody DeleteStoreRequest request) {
        return storeDubboService.deleteStore(request);
    }

    @PostMapping("store/checkStoreName")
    @ResponseBody
    public DataResult<Boolean> checkStoreName(@RequestBody CheckStoreNameRequest request) {
        return storeDubboService.checkStoreName(request);
    }

    @PostMapping("store/getStoreById")
    @ResponseBody
    public DataResult<StorePo> getStoreById(@RequestBody GetStoreByIdRequest request) {
        return storeDubboService.getStoreById(request);
    }

    @PostMapping("store/updateStore")
    @ResponseBody
    public DataResult<Integer> updateStore(@RequestBody UpdateStoreRequest request) {
        return storeDubboService.updateStore(request);
    }

    @PostMapping("businessDistrict/searchBusinessDistrict")
    @ResponseBody
    public DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(@RequestBody SearchBusinessDistrictRequest request) {
        return businessDistrictDubboService.searchBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/addBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> addBusinessDistrict(@RequestBody AddBusinessDistrictRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return businessDistrictDubboService.addBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/deleteBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> deleteBusinessDistrict(@RequestBody DeleteBusinessDistrictRequest request) {
        return businessDistrictDubboService.deleteBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/checkBusinessDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessDistrictName(@RequestBody CheckBusinessDistrictNameRequest request) {
        return businessDistrictDubboService.checkBusinessDistrictName(request);
    }

    @PostMapping("businessDistrict/updateBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> updateBusinessDistrict(@RequestBody UpdateBusinessDistrictRequest request) {
        return businessDistrictDubboService.updateBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/getBusinessDistrictById")
    @ResponseBody
    public DataResult<BusinessDistrictPo> getBusinessDistrictById(@RequestBody GetBusinessDistrictByIdRequest request) {
        return businessDistrictDubboService.getBusinessDistrictById(request);
    }

    @PostMapping("businessDistrict/selectDistrictTypes")
    @ResponseBody
    public DataResult<List<EnumItemPo>> selectDistrictTypes(@RequestBody GetBusinessDistrictByIdRequest request) {
        return businessDistrictDubboService.selectDistrictTypes(request);
    }

    @PostMapping("enum/searchEnum")
    @ResponseBody
    public DataResult<List<EnumPo>> searchEnum(@RequestBody SearchEnumRequest request) {
        return enumDubboService.searchEnum(request);
    }

    @PostMapping("enum/searchEnumItem")
    @ResponseBody
    public DataResult<List<EnumItemPo>> searchEnumItem(@RequestBody SearchEnumItemRequest request) {
        return enumItemDubboService.searchEnumItem(request);
    }

    @PostMapping("enum/batchAddEnumItem")
    @ResponseBody
    public DataResult<Boolean> batchAddEnumItem(@RequestBody BatchAddEnumItemRequest request) {
        return enumItemDubboService.batchAddEnumItem(request);
    }

    @PostMapping("enum/batchDeleteAndUpdateEnumItem")
    @ResponseBody
    public DataResult<Boolean> batchDeleteAndUpdateEnumItem(@RequestBody BatchDeleteAndUpdateEnumItemRequest request) {
        return enumItemDubboService.batchDeleteAndUpdateEnumItem(request);
    }

    @PostMapping("enum/checkEnumItemName")
    @ResponseBody
    public DataResult<Boolean> checkEnumItemName(@RequestBody CheckEnumItemNameRequest request) {
        return enumItemDubboService.checkEnumItemName(request);
    }


    @PostMapping("officeDistrict/searchOfficeDistrict")
    @ResponseBody
    public DataResult<PageInfo<OfficeDistrictPo>> searchByCriteriaForPage(@RequestBody SearchOfficeDistrictRequest request) {
        return officeDistrictDubboService.searchByCriteriaForPage(request);
    }

    @PostMapping("officeDistrict/getAllOfficeDistrict")
    @ResponseBody
    public DataResult<List<OfficeDistrictPo>> getAllOfficeDistrict(@RequestBody GetAllOfficeDistrictRequest request) {
        return officeDistrictDubboService.getAllOfficeDistrict(request);
    }


    @PostMapping("officeDistrict/getOfficeDistrictById")
    @ResponseBody
    public DataResult<OfficeDistrictPo> getOfficeDistrictById(@RequestBody GetOfficeDistrictByIdRequest request) {
        return officeDistrictDubboService.getOfficeDistrictById(request);
    }

    @PostMapping("officeDistrict/checkOfficeDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkOfficeDistrictName(@RequestBody CheckOfficeDistrictNameRequest request) {
        return officeDistrictDubboService.checkOfficeDistrictName(request);
    }

    @PostMapping("officeDistrict/deleteOfficeDistrict")
    @ResponseBody
    public DataResult<Boolean> deleteOfficeDistrict(@RequestBody DeleteOfficeDistrictRequest request) {
        return officeDistrictDubboService.deleteOfficeDistrict(request);
    }

    @PostMapping("officeDistrict/addOfficeDistrict")
    @ResponseBody
    public DataResult<Boolean> addOfficeDistrict(@RequestBody AddOrUpdateOfficeDistrictRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return officeDistrictDubboService.addOfficeDistrict(request);
    }

    @PostMapping("officeDistrict/updateOfficeDistrict")
    @ResponseBody
    public DataResult<Boolean> updateOfficeDistrict(@RequestBody AddOrUpdateOfficeDistrictRequest request) {
        return officeDistrictDubboService.updateOfficeDistrict(request);
    }
    @PostMapping("shopDistrict/searchShopDistrict")
    @ResponseBody
    public DataResult<PageInfo<ShopDistrictPo>> searchByCriteriaForPage(@RequestBody SearchShopDistrictRequest request) {
        return shopDistrictDubboService.searchByCriteriaForPage(request);
    }

    @PostMapping("shopDistrict/getShopDistrictById")
    @ResponseBody
    public DataResult<ShopDistrictPo> getShopDistrictById(@RequestBody GetShopDistrictByIdRequest request) {
        return shopDistrictDubboService.getShopDistrictById(request);
    }

    @PostMapping("shopDistrict/checkShopDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkShopDistrictName(@RequestBody CheckShopDistrictNameRequest request) {
        return shopDistrictDubboService.checkShopDistrictName(request);
    }

    @PostMapping("shopDistrict/deleteShopDistrict")
    @ResponseBody
    public DataResult<Boolean> deleteShopDistrict(@RequestBody DeleteShopDistrictRequest request) {
        return shopDistrictDubboService.deleteShopDistrict(request);
    }

    @PostMapping("shopDistrict/addShopDistrict")
    @ResponseBody
    public DataResult<Boolean> addShopDistrict(@RequestBody AddOrUpdateShopDistrictRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return shopDistrictDubboService.addShopDistrict(request);
    }

    @PostMapping("shopDistrict/updateShopDistrict")
    @ResponseBody
    public DataResult<Boolean> updateShopDistrict(@RequestBody AddOrUpdateShopDistrictRequest request) {
        return shopDistrictDubboService.updateShopDistrict(request);
    }

    @PostMapping("shopDistrict/getAllShopDistrict")
    @ResponseBody
    public DataResult<List<ShopDistrictPo>> getAllShopDistrict(@RequestBody GetAllShopDistrictRequest request) {
        return shopDistrictDubboService.getAllShopDistrict(request);
    }

    @PostMapping("officeZone/searchOfficeZone")
    @ResponseBody
    public DataResult<List<OfficeZonePo>> searchOfficeZone(@RequestBody SearchOfficeZoneRequest request) {
        return officeZoneDubboService.searchOfficeZone(request);
    }

    @PostMapping("officeZone/searchOfficeZonePage")
    @ResponseBody
    public DataResult<PageInfo<OfficeZonePo>> searchOfficeZonePage(@RequestBody SearchOfficeZoneRequest request) {
        return officeZoneDubboService.searchOfficeZonePage(request);
    }

    @PostMapping("officeZone/checkOfficeZoneName")
    @ResponseBody
    public DataResult<Boolean> checkOfficeZoneName(@RequestBody CheckOfficeZoneNameRequest request) {
        return officeZoneDubboService.checkOfficeZoneName(request);
    }

    @PostMapping("officeZone/addOfficeZone")
    @ResponseBody
    public DataResult<Integer> addOfficeZone(@RequestBody AddOrUpdateOfficeZoneRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return officeZoneDubboService.addOfficeZone(request);
    }

    @PostMapping("officeZone/deleteOfficeZone")
    @ResponseBody
    public DataResult<Integer> deleteOfficeZone(@RequestBody DeleteOfficeZoneRequest request) {
        return officeZoneDubboService.deleteOfficeZone(request);
    }

    @PostMapping("officeZone/getOfficeZoneById")
    @ResponseBody
    public DataResult<OfficeZonePo> getOfficeZoneById(@RequestBody GetOfficeZoneByIdRequest request) {
        return officeZoneDubboService.getOfficeZoneById(request);
    }

    @PostMapping("officeZone/updateOfficeZone")
    @ResponseBody
    public DataResult<Integer> updateOfficeZone(@RequestBody AddOrUpdateOfficeZoneRequest request) {
        return officeZoneDubboService.updateOfficeZone(request);
    }

    @PostMapping("shopZone/searchShopZone")
    @ResponseBody
    public DataResult<List<ShopZonePo>> searchShopZone(@RequestBody SearchShopZoneRequest request) {
        return shopZoneDubboService.searchShopZone(request);
    }
    @PostMapping("shopZone/searchShopZonePage")
    @ResponseBody
    public DataResult<PageInfo<ShopZonePo>> searchShopZonePage(@RequestBody SearchShopZoneRequest request) {
        return shopZoneDubboService.searchShopZonePage(request);
    }

    @PostMapping("shopZone/checkShopZoneName")
    @ResponseBody
    public DataResult<Boolean> checkShopZoneName(@RequestBody CheckShopZoneNameRequest request) {
        return shopZoneDubboService.checkShopZoneName(request);
    }

    @PostMapping("shopZone/addShopZone")
    @ResponseBody
    public DataResult<Integer> addShopZone(@RequestBody AddOrUpdateShopZoneRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return shopZoneDubboService.addShopZone(request);
    }

    @PostMapping("shopZone/deleteShopZone")
    @ResponseBody
    public DataResult<Integer> deleteShopZone(@RequestBody DeleteShopZoneRequest request) {
        return shopZoneDubboService.deleteShopZone(request);
    }

    @PostMapping("shopZone/getShopZoneById")
    @ResponseBody
    public DataResult<ShopZonePo> getShopZoneById(@RequestBody GetShopZoneByIdRequest request) {
        return shopZoneDubboService.getShopZoneById(request);
    }

    @PostMapping("shopZone/updateShopZone")
    @ResponseBody
    public DataResult<Integer> updateShopZone(@RequestBody AddOrUpdateShopZoneRequest request) {
        return shopZoneDubboService.updateShopZone(request);
    }

    /**
     * 城市
     * @return
     */
    @PostMapping("/city/list")
    @ResponseBody
    public PagingResult<CityView> queryCityList(){
        PagingResult<CityView> cities= dictionaryService.queryCities();
        return cities;
    }

    /**
     * 行政区
     * @param request
     * @return
     */
    @PostMapping("/district/list")
    @ResponseBody
    public PagingResult<DistrictView> queryDistrictList(@RequestBody SearchDistrictRequest request){
        PagingResult<DistrictView> districts= dictionaryService.queryDistricts(request);
        return districts;
    }

    /**
     * 板块
     * @param request
     * @return
     */
    @PostMapping("/gscope/list")
    @ResponseBody
    public PagingResult<GscopeView> queryGscopeList(@RequestBody SearchGscopeRequest request){
        PagingResult<GscopeView> gscopes= dictionaryService.queryGscopes(request);
        return gscopes;
    }

    /**
     * 住宅战区（城区）
     * @param request
     * @return
     */
    @PostMapping("/webDistrict/list")
    @ResponseBody
    public PagingResult<DistrictView> queryWebDistrictList(@RequestBody SearchBusinessDistrictRequest request){
        PagingResult<DistrictView> districts= dictionaryService.queryWebDistricts(request);
        return districts;
    }

    /**
     * 住宅片区（片区）
     * @param
     * @return
     */
    @PostMapping("/businessZone/list")
    @ResponseBody
    public PagingResult<BusinessZoneView> queryBusinessZoneList(@RequestBody SearchBusinessZoneRequest request){
        PagingResult<BusinessZoneView> businessZones= dictionaryService.queryBusinessZones(request);
        return businessZones;
    }

    /**
     * 街道
     * @param request
     * @return
     */
    @PostMapping("/street/list")
    @ResponseBody
    public DataResult<PageInfo<StreetPo>> queryStreetList(@RequestBody SearchStreetRequest request){
        DataResult<PageInfo<StreetPo>> streets= streetDubboService.searchStreet(request);
        return streets;
    }


    /**
     * 字典列表
     * @param request
     * @return
     */
    @PostMapping("/enumitem/list")
    @ResponseBody
    public PagingResult<EnumItemView> queryPropertyUsageList(@RequestBody SearchEnumItemRequest request){
        PagingResult<EnumItemView> pagingResults= dictionaryService.queryEnumItems(request);
        return pagingResults;
    }

    /**
     * 经纬度获取片区
     */
    @PostMapping("/BusinessZoneByLatLong")
    @ResponseBody
    public DataResult<BusinessZonePo> getBusinessZoneByLatLong(@RequestBody GetBusinessZoneByLatLongRequest request) {
        return businessZoneDubboService.getBusinessZoneByLatLong(request);
    }

    /**
     * 经纬度获取板块
     * @param request
     * @return
     */
    @PostMapping("/GscopeByLatLong")
    @ResponseBody
    public DataResult<GscopePo> getGscopeByLatLong(@RequestBody GetGscopeByLatLongRequest request){
        return gscopeDubboService.getGscopeByLatLong(request);
    }
}

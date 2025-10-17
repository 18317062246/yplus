package com.centaline.hdc.web.service;

import com.centaline.hdc.dubbo.impl.baseinfo.*;
import com.centaline.hdc.entity.dto.request.businessDistrict.SearchBusinessDistrictRequest;
import com.centaline.hdc.entity.dto.request.businessZone.SearchBusinessZoneRequest;
import com.centaline.hdc.entity.dto.request.district.SearchDistrictRequest;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.centaline.hdc.entity.dto.request.gscope.SearchGscopeRequest;
import com.centaline.hdc.entity.dto.request.line.*;
import com.centaline.hdc.entity.po.baseInfo.*;
import com.centaline.hdc.entity.vo.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.city.GetAllCityInfoRequest;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.utils.ConvertUtils;
import com.centaline.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

@Service
public class DictionaryService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @DubboReference(interfaceClass = ICityDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ICityDubboService cityDubboService;

    @DubboReference(interfaceClass = ILineDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ILineDubboService lineDubboService;

    @DubboReference(interfaceClass = IDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IDistrictDubboService districtDubboService;

    @DubboReference(interfaceClass = IBusinessDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessDistrictDubboService businessDistrictDubboService;

    @DubboReference(interfaceClass = IBusinessZoneDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessZoneDubboService businessZoneDubboService;

    @DubboReference(interfaceClass = IGscopeDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IGscopeDubboService gscopeDubboService;

    @DubboReference(interfaceClass = IEnumItemDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEnumItemDubboService enumItemDubboService;

    /**
     * searchLine
     *
     * @return
     */
    public DataResult<List<LinePo>> searchLine(SearchLineRequest request) {
        DataResult<List<LinePo>> result = lineDubboService.searchLine(request);
        return result;
    }

    /**
     * addLine
     *
     * @return
     */
    public DataResult<Integer> addLine(AddLineRequest request) {
        DataResult<Integer> result = lineDubboService.addLine(request);
        return result;
    }

    /**
     * batchDeleteLine
     *
     * @return
     */
    public DataResult<Integer> batchDeleteLine(BatchDeleteLineRequest request) {
        DataResult<Integer> result =lineDubboService.batchDeleteLine(request);
        return result;
    }

    /**
     * checkLineName
     *
     * @return
     */
    public DataResult<Boolean> checkLineName(CheckLineNameRequest request) {
        DataResult<Boolean> result = lineDubboService.checkLineName(request);
        return result;
    }

    /**
     * getLineById
     *
     * @return
     */
    public DataResult<LinePo> getLineById(GetLineByIdRequest request) {
        DataResult<LinePo> result = lineDubboService.getLineById(request);
        return result;
    }

    /**
     * updateLine
     *
     * @return
     */
    public DataResult<Integer> updateLine(UpdateLineRequest request) {
        DataResult<Integer> result = lineDubboService.updateLine(request);
        return result;
    }
    /**
     * 城市
     * @return
     */
    public PagingResult<CityView> queryCities() {
        DataResult<List<CityPo>> result = cityDubboService.getAllCityInfo(new GetAllCityInfoRequest());
        return ConvertUtils.CityPosToCityViews(result) ;
    }

    /**
     * 行政区
     *
     * @return
     */
    public PagingResult<DistrictView> queryDistricts(SearchDistrictRequest request) {
        DataResult<PageInfo<DistrictPo>> result = new DataResult<PageInfo<DistrictPo>>();
        result=districtDubboService.searchDistrict(request);
        return ConvertUtils.DistrictPosToDistrictViews(result) ;

    }

    /**
     * 官网城区
     * @param
     * @return
     */
    public PagingResult<DistrictView> queryWebDistricts(SearchBusinessDistrictRequest request) {

        DataResult<PageInfo<BusinessDistrictPo>> result = new DataResult<>();
        result=businessDistrictDubboService.searchBusinessDistrict(request);
        return ConvertUtils.BusinessDistrictPosToDistrictViews(result) ;
    }

    /**
     * 地理片区
     *
     * @return
     */
    public PagingResult<BusinessZoneView> queryBusinessZones(SearchBusinessZoneRequest request) {
        DataResult<PageInfo<BusinessZonePo>> result = new DataResult<>();
        result = businessZoneDubboService.searchBusinessZone(request);
        return ConvertUtils.BusinessZonePosToBusinessZoneViews(result) ;
    }

    /**
     * 板块
     *
     * @return
     */
    public PagingResult<GscopeView> queryGscopes(SearchGscopeRequest request) {
        DataResult<PageInfo<GscopePo>>  result = new DataResult<>();
        result=gscopeDubboService.searchGscope(request);
        return ConvertUtils.GscopePosToGscopeViews(result) ;
    }

    /**
     * 物业类型
     * @return
     */
    public PagingResult<EnumItemView> queryEnumItems(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<>();
        result=enumItemDubboService.searchEnumItem(request);
        return ConvertUtils.EnumItemPosToPropertyUsageViews(result) ;
    }

    public DataResult<List<EnumItemPo>> queryEnumItemPos(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<>();
        result=enumItemDubboService.searchEnumItem(request);
        return result;
    }

    public PagingResult<EnumItemPo> queryEnumItemPosNew(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<>();
        result=enumItemDubboService.searchEnumItem(request);
        return  ConvertUtils.EnumItemPosToEnumItemPos(result);
    }

    public DataResult<List<EnumItemPo>> queryPropertyUsageEnumItemPos(List<String> propertyUsages) {
        List<EnumItemPo> enumItemPos=new ArrayList<>();
        SearchEnumItemRequest searchEnumItemRequest =new SearchEnumItemRequest();
        searchEnumItemRequest.setIsShow(true);
        searchEnumItemRequest.setEnumName(StringConstants.PropertyUsage);
        DataResult<List<EnumItemPo>> enumItemPosDataResult= queryEnumItemPos(searchEnumItemRequest);
        if(enumItemPosDataResult.getResultNo()==0){
            ObjectMapper objectMapper = new ObjectMapper();
            List<LinkedHashMap> linkedHashMaps=objectMapper.convertValue(enumItemPosDataResult.getResult(),List.class);

            for (LinkedHashMap linkedHashMap :linkedHashMaps){
                EnumItemPo enumItemPo= objectMapper.convertValue(linkedHashMap,EnumItemPo.class);
                propertyUsages.stream().filter(t -> Objects.equals(t, enumItemPo.getItemID().toString())).findFirst().ifPresent(propertyUsage -> enumItemPos.add(enumItemPo));
            }
            return DataResult.Success(enumItemPos);
        }
        return DataResult.Fail(enumItemPosDataResult.getResultNo(),enumItemPosDataResult.getMessage());
    }

}

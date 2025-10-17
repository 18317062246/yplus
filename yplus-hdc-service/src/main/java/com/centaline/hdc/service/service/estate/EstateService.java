package com.centaline.hdc.service.service.estate;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.estate.*;
import com.centaline.hdc.entity.dto.response.estate.SearchEstateAddressResponse;
import com.centaline.hdc.entity.enums.*;
import com.centaline.hdc.entity.po.baseInfo.*;
import com.centaline.hdc.entity.po.criteria.*;
import com.centaline.hdc.entity.po.enumItem.EnumPo;
import com.centaline.hdc.entity.po.estate.*;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.*;
import com.centaline.hdc.service.dao.estate.BuildingDao;
import com.centaline.hdc.service.dao.estate.EstateDao;
import com.centaline.hdc.service.dao.estate.EstateUplinkInfoDao;
import com.centaline.hdc.service.utils.CompareUtils.CompareUtils;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.file.ImportEstateReguest;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateErrorData;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.dto.response.clean.OperateResult;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.building.BuildingSchoolPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 楼盘服务
 * */
@Service
public class EstateService {

    @Autowired
    private EstateDao estateDao;
    @Autowired
    private SchoolDao schoolDao;
    @Autowired
    private DistrictDao districtDao;
    @Autowired
    private BusinessZoneDao zoneDao;
    @Autowired
    private BusinessDistrictDao businessDistrictDao;
    @Autowired
    private GscopeDao gscopeDao;
    @Autowired
    private StreetDao streetDao;
    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private EstateUplinkInfoDao estateUplinkInfoDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private RecycleBinDao recycleBinDao;

    @Autowired
    private ServiceAppConfig serviceAppConfig;

    @Autowired
    private StationDao stationDao;
    @Autowired
    private CompareUtils<EstatePo> compareUtils;
    @Autowired
    private CompareUtils<EstateUplinkInfoPo> estateUplinkInfoPocompareUtils;
    @Autowired
    private ShopDistrictDao shopDistrictDao;
    @Autowired
    private ShopZoneDao shopZoneDao;
    @Autowired
    private OfficeDistrictDao officeDistrictDao;
    @Autowired
    private OfficeZoneDao officeZoneDao;
    @Autowired
    private CityDao cityDao;
    @Autowired
    private EnumDao enumDao;
    @Autowired
    private CCAIUpdateDao ccaiUpdateDao;


    /**
     * 楼盘列表分页查询
     */
    public PageInfo<EstatePo> searchEstate(SearchEstateRequest request) {

        EstateCriteria criteria = new EstateCriteria();
        BeanUtils.copyProperties(request, criteria);
        if (criteria.getCityId() == null || criteria.getCityId() == 0) {
            criteria.setCityId(serviceAppConfig.cityId);
        }
        return estateDao.searchByCriteria(criteria);
    }

    public PageInfo<EstatePo> searchByCriteriaByZoneId(SearchEstateRequest request) {
        EstateCriteria criteria = new EstateCriteria();
        BeanUtils.copyProperties(request, criteria);
        if (criteria.getCityId() == null || criteria.getCityId() == 0) {
            criteria.setCityId(serviceAppConfig.cityId);
        }
        return estateDao.searchByCriteriaByZoneId(criteria);
    }

    public PageInfo<EstatePo> searchByCriteriaByShopZoneId(SearchEstateRequest request) {
        EstateCriteria criteria = new EstateCriteria();
        BeanUtils.copyProperties(request, criteria);
        if (criteria.getCityId() == null || criteria.getCityId() == 0) {
            criteria.setCityId(serviceAppConfig.cityId);
        }
        return estateDao.searchByCriteriaByShopZoneId(criteria);
    }

    public PageInfo<EstatePo> searchByCriteriaByOfficeZoneId(SearchEstateRequest request) {
        EstateCriteria criteria = new EstateCriteria();
        BeanUtils.copyProperties(request, criteria);
        if (criteria.getCityId() == null || criteria.getCityId() == 0) {
            criteria.setCityId(serviceAppConfig.cityId);
        }
        return estateDao.searchByCriteriaByOfficeZoneId(criteria);
    }

    /**
     * 添加楼盘
     */
    public Boolean addEstate(AddEstateRequest request) {
        if (request.getModel() == null || request.getModel().getDistrictID() == 0
                || request.getModel().getGscopeID() == 0 || request.getModel().getZoneID() == 0
                || request.getModel().getCityID() == 0) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        if (serviceAppConfig.isShenZhen()) {
            if (request.getModel().getBusinessDistrictID() == 0 || request.getModel().getShopDistrictID() == 0 ||
                    request.getModel().getShopZoneID() == 0 || request.getModel().getOfficeDistrictID() == 0 ||
                    request.getModel().getOfficeZoneID() == 0) {
                throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
            }
        }
        EstatePo estate = request.getModel();
        //上海判断区域板块是否重复楼盘名称
        Integer i = estateDao.existsEstate(estate.getCityID(), estate.getDistrictID(), estate.getEstateName(), null, estate.getIsBigEstate());
        if (i > 0) {
            throw new RuntimeException(ResultCode.EstateExists.getCode().toString());
        }
        //深圳判断各个战区是否重复楼盘名称
        if (estate.getBusinessDistrictID() != null && estate.getBusinessDistrictID() != 0) {
            BusinessDistrictPo districtPo = businessDistrictDao.getById(estate.getBusinessDistrictID());
            if (districtPo == null) {
                throw new RuntimeException(ResultCode.BusinessDistrictNotFound.getCode().toString());
            }
            if (!"无".equals(districtPo.getBusinessDistrictName())) {
                Integer exists = estateDao.existsEstateBusinessDistrictID(estate.getCityID(), estate.getBusinessDistrictID(), estate.getEstateName(), estate.getIsBigEstate(), null);
                if (exists > 0) {
                    throw new RuntimeException(ResultCode.EstateExistsBusinessDistrict.getCode().toString());
                }
            }
            request.getModel().setBusinessDistrictName(districtPo.getBusinessDistrictName());
        }
        if (estate.getShopDistrictID() != null && estate.getShopDistrictID() != 0) {
            ShopDistrictPo shopDistrictPo = shopDistrictDao.getById(estate.getShopDistrictID());
            if (shopDistrictPo == null) {
                throw new RuntimeException(ResultCode.ShopDistrictNotFound.getCode().toString());
            }
            if (!"无".equals(shopDistrictPo.getShopDistrictName())) {
                Integer exists = estateDao.existsEstateShopDistrictID(estate.getCityID(), estate.getShopDistrictID(), estate.getEstateName(), estate.getIsBigEstate(), null);
                if (exists > 0) {
                    throw new RuntimeException(ResultCode.EstateExistsShopDistrict.getCode().toString());
                }
            }
            request.getModel().setShopDistrictName(shopDistrictPo.getShopDistrictName());
        }
        if (estate.getOfficeDistrictID() != null && estate.getOfficeDistrictID() != 0) {
            OfficeDistrictPo officeDistrictPo = officeDistrictDao.getById(estate.getOfficeDistrictID());
            if (officeDistrictPo == null) {
                throw new RuntimeException(ResultCode.OfficeDistrictNotFound.getCode().toString());
            }
            if (!"无".equals(officeDistrictPo.getOfficeDistrictName())) {
                Integer exists = estateDao.existsEstateOfficeDistrictID(estate.getCityID(), estate.getOfficeDistrictID(), estate.getEstateName(), estate.getIsBigEstate(), null);
                if (exists > 0) {
                    throw new RuntimeException(ResultCode.EstateExistsOfficeDistrict.getCode().toString());
                }
            }
            request.getModel().setOfficeDistrictName(officeDistrictPo.getOfficeDistrictName());
        }
        if ("无".equals(request.getModel().getBusinessDistrictName()) && "无".equals(request.getModel().getShopDistrictName())
                && "无".equals(request.getModel().getOfficeDistrictName()) && estate.getDistrictID() > 0) {
            Integer exists = estateDao.existsEstate(estate.getCityID(), estate.getDistrictID(), estate.getEstateName(), null, estate.getIsBigEstate());
            if (exists > 0) {
                throw new RuntimeException(ResultCode.EstateExists.getCode().toString());
            }
        }
        DistrictPo district = districtDao.getById(estate.getDistrictID());
        if (district == null) {
            throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
        }
        estate.setDistrictName(district.getDistrictName());

        BusinessZonePo zone = null;
        if (estate.getZoneID() != null && estate.getZoneID() != 0) {
            zone = zoneDao.getById(estate.getZoneID());
            if (zone == null) {
                throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
            }
        }
        GscopePo gscope = gscopeDao.getById(estate.getGscopeID());
        if (gscope == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }
        estate.setGscopeName(gscope.getGscopeName());

        StreetPo streetPo = null;
        if (estate.getStreetID() != null && estate.getStreetID() != 0) {
            streetPo = streetDao.getById(estate.getStreetID());
            if (streetPo == null) {
                throw new RuntimeException(ResultCode.StreetNotFound.getCode().toString());
            }
            estate.setStreetName(streetPo.getStreetName());
        }

        if (serviceAppConfig.isShenZhen()) {
            if (estate.getBusinessDistrictID() != null && estate.getBusinessDistrictID() != 0) {
                BusinessDistrictPo districtPo = businessDistrictDao.getById(estate.getBusinessDistrictID());
                if (districtPo == null) {
                    throw new RuntimeException(ResultCode.BusinessDistrictNotFound.getCode().toString());
                }
                estate.setBusinessDistrictName(districtPo.getBusinessDistrictName());
            }
        }
        CityPo cityPo = null;
        if (estate.getCityID() != null && estate.getCityID() != 0) {
            cityPo = cityDao.getByCityID(estate.getCityID());
            if (cityPo == null) {
                throw new RuntimeException(ResultCode.CityNotFound.getCode().toString());
            }
            estate.setCityName(cityPo.getCityName());
        }
        //先添加手动输入的地址
        if (!CollectionUtils.isEmpty(estate.getDetailAddressList())) {
            List<String> addressList = new ArrayList<>();
            //判断手动输入的地址是否重复
            for (EstateAddressPo addressPo : estate.getDetailAddressList()) {
                if (addressPo.getAddressID() == null || addressPo.getAddressID() == 0) {
                    if (!addressList.contains(addressPo.getAddress())) {
                        addressList.add(addressPo.getAddress());
                    } else {
                        throw new RuntimeException(ResultCode.AddressRepeat.getCode().toString());
                    }
                }
            }
            for (EstateAddressPo addressPo : estate.getDetailAddressList()) {
                if (addressPo.getAddressID() == null || addressPo.getAddressID() == 0) {
                    Integer addressId = estateDao.insertEstateAddress(addressPo.getAddress());
                    addressPo.setAddressID(addressId);
                }
            }
        }
        EstatePo result = null;
        try {
            result = estateDao.insert(estate);
        } catch (Exception ex) {
            Throwable throwable = new Throwable(String.format("新增楼盘异常：%s", ex.getMessage()));
            throw new RuntimeException(throwable);
        }
        //写字楼添加附属信息
        if (estate.getUplinkInfo() == null) {
            estate.setUplinkInfo(new EstateUplinkInfoPo());
        }
        estate.getUplinkInfo().setEstateID(result.getEstateID());
        try {
            estateUplinkInfoDao.insert(estate.getUplinkInfo());
        } catch (Exception ex) {
            Throwable throwable = new Throwable(String.format("新增楼盘附加信息异常：%s", ex.getMessage()));
            throw new RuntimeException(throwable);
        }

        String logUplinkInfoDetail = String.format("新增楼盘附加工商写字楼信息%s",
                estate.getEstateID());
        operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Add, logUplinkInfoDetail);

        // 判断功能模块
        FunctionModuleEnum functionModuleEnum = FunctionModuleEnum.EstateManager;
        if (FunctionModuleEnum.EstateFrame.getKey().equals(estate.getOperationSource())) {
            functionModuleEnum = FunctionModuleEnum.EstateFrame;
        } else if (FunctionModuleEnum.BigEstateManager.getKey().equals(estate.getOperationSource())) {
            functionModuleEnum = FunctionModuleEnum.BigEstateManager;
        }

        EstatePo estatePo = estateDao.getById(result.getEstateID());
        String logDetail = String.format("新增楼盘：%s <br/> 城市名称: %s <br/>行政区名称: %s <br/> 住宅片区: %s <br/> 板块：%s <br/>楼盘编码：%s",
                estate.getEstateName(), cityPo == null ? "" : cityPo.getCityName(), district.getDistrictName(), zone == null ? "" : zone.getZoneName(), estate.getGscopeName(), estatePo.getEstateCode());
        operationLogService.insert(functionModuleEnum, OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Add, logDetail);
        return result.getEstateID() > 0;
    }

    /**
     * 修改楼盘信息
     */
    public Boolean editEstate(EditEstateRequest request) {

        EstatePo estate = request.getModel();
        if (estate == null || estate.getEstateID() <= 0 || StringUtils.isEmpty(estate.getEstateName())) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstatePo oldEstate = estateDao.getById(estate.getEstateID());
        if (oldEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        //端口房源对应名称 独立处理
        estate.setEstatePeerCompanyEstates(null);

        //上海判断区域板块是否重复楼盘名称
        Integer i = estateDao.existsEstate(estate.getCityID(), estate.getDistrictID(), estate.getEstateName(), estate.getEstateID(), estate.getIsBigEstate());
        if (i > 0) {
            throw new RuntimeException(ResultCode.EstateExists.getCode().toString());
        }
        //深圳判断各个战区是否重复楼盘名称
        if (estate.getBusinessDistrictID() != null && estate.getBusinessDistrictID() != 0) {
            BusinessDistrictPo districtPo = businessDistrictDao.getById(estate.getBusinessDistrictID());
            if (districtPo == null) {
                throw new RuntimeException(ResultCode.BusinessDistrictNotFound.getCode().toString());
            }
            if (!"无".equals(districtPo.getBusinessDistrictName())) {
                Integer exists = estateDao.existsEstateBusinessDistrictID(estate.getCityID(), estate.getBusinessDistrictID(), estate.getEstateName(), estate.getIsBigEstate(), estate.getEstateID());
                if (exists > 0) {
                    throw new RuntimeException(ResultCode.EstateExistsBusinessDistrict.getCode().toString());
                }
            }
            request.getModel().setBusinessDistrictName(districtPo.getBusinessDistrictName());
        }
        if (estate.getShopDistrictID() != null && estate.getShopDistrictID() != 0) {
            ShopDistrictPo shopDistrictPo = shopDistrictDao.getById(estate.getShopDistrictID());
            if (shopDistrictPo == null) {
                throw new RuntimeException(ResultCode.ShopDistrictNotFound.getCode().toString());
            }
            if (!"无".equals(shopDistrictPo.getShopDistrictName())) {
                Integer exists = estateDao.existsEstateShopDistrictID(estate.getCityID(), estate.getShopDistrictID(), estate.getEstateName(), estate.getIsBigEstate(), estate.getEstateID());
                if (exists > 0) {
                    throw new RuntimeException(ResultCode.EstateExistsShopDistrict.getCode().toString());
                }
            }
            request.getModel().setShopDistrictName(shopDistrictPo.getShopDistrictName());
        }
        if (estate.getOfficeDistrictID() != null && estate.getOfficeDistrictID() != 0) {
            OfficeDistrictPo officeDistrictPo = officeDistrictDao.getById(estate.getOfficeDistrictID());
            if (officeDistrictPo == null) {
                throw new RuntimeException(ResultCode.OfficeDistrictNotFound.getCode().toString());
            }
            if (!"无".equals(officeDistrictPo.getOfficeDistrictName())) {
                Integer exists = estateDao.existsEstateOfficeDistrictID(estate.getCityID(), estate.getOfficeDistrictID(), estate.getEstateName(), estate.getIsBigEstate(), estate.getEstateID());
                if (exists > 0) {
                    throw new RuntimeException(ResultCode.EstateExistsOfficeDistrict.getCode().toString());
                }
            }
            request.getModel().setOfficeDistrictName(officeDistrictPo.getOfficeDistrictName());
        }
        if ("无".equals(request.getModel().getBusinessDistrictName()) && "无".equals(request.getModel().getShopDistrictName())
                && "无".equals(request.getModel().getOfficeDistrictName()) && estate.getDistrictID() > 0) {
            Integer exists = estateDao.existsEstate(estate.getCityID(), estate.getDistrictID(), estate.getEstateName(), estate.getEstateID(), estate.getIsBigEstate());
            if (exists > 0) {
                throw new RuntimeException(ResultCode.EstateExists.getCode().toString());
            }
        }
        String logDetail = "";
        // 改为StringBuilder 避免String字符串频繁拼接浪费内存空间
        StringBuilder logDetailBuilder = new StringBuilder(400);
        // 获取其他变更日志
        this.getChangeLog(estate, oldEstate, logDetailBuilder);

        // 清洗后锁定【楼盘编号】楼盘名称  例：清洗后锁定BJ01010联合大厦
        // 解锁【楼盘编号】楼盘名称 例：解锁BJ01010联合大厦
        String logDetail2 = "";
        String logDetail3 = "";

        if ((estate.getIsLock() != null && estate.getIsLock()) && (oldEstate.getIsLock() != null && !oldEstate.getIsLock())) {
            logDetail2 = String.format("清洗后锁定：%s→%s", estate.getEstateCode(), estate.getEstateName());
        } else if ((estate.getIsLock() != null && !estate.getIsLock()) && (oldEstate.getIsLock() != null && oldEstate.getIsLock())) {
            logDetail3 = String.format("解锁：%s→%s", estate.getEstateCode(), estate.getEstateName());
        }
        // 记录地铁站点变更信息
        if (estate.getStationIds() != null) {
            estate.setStationIds(estate.getStationIds().stream().filter(x -> (x != null && x > 0)).distinct().collect(Collectors.toList()));
        }
        List<Integer> stationIds = estate.getStationIds();
        StringBuilder stationLog = new StringBuilder(200);
        if (CollectionUtil.isNotEmpty(stationIds)) {
            List<EstateStationPo> estateStationPos = estateDao.getEstateStationByEstateId(estate.getEstateID());
            List<Integer> collect = estateStationPos.stream().map(EstateStationPo::getStationID).collect(Collectors.toList());
            // 取差集  新与旧的差集 （新增的站点）
            List<Integer> addList = stationIds.stream().filter(item -> !collect.contains(item)).collect(Collectors.toList());
            // // 取差集  旧与新的差集 （删除的站点）
            List<Integer> dellist = collect.stream().filter(item -> !stationIds.contains(item)).collect(Collectors.toList());
            //新增日志
            if (CollectionUtil.isNotEmpty(addList)) {
                List<StationPo> addStations = stationDao.getByIds(addList);
                addStations.forEach(addStation -> {
                    stationLog.append(String.format("新增地铁线路：%s、站点：%s", addStation.getLineName(), addStation.getStationName()));
                });
            }
            // 删除日志
            if (CollectionUtil.isNotEmpty(dellist)) {
                List<StationPo> delStations = stationDao.getByIds(dellist);
                delStations.forEach(delStation -> {
                    stationLog.append(String.format("删除地铁线路：%s、站点：%s", delStation.getLineName(), delStation.getStationName()));
                });
            }
        }
        //先添加手动输入的地址
        if (!CollectionUtils.isEmpty(estate.getDetailAddressList())) {
            List<String> addressList = new ArrayList<>();
            for (EstateAddressPo addressPo : estate.getDetailAddressList()) {
                //判断手动输入的地址是否重复
                if (addressPo.getAddressID() == null || addressPo.getAddressID() == 0) {
                    if (!addressList.contains(addressPo.getAddress())) {
                        addressList.add(addressPo.getAddress());
                    } else {
                        throw new RuntimeException(ResultCode.AddressRepeat.getCode().toString());
                    }
                }
            }
            for (EstateAddressPo addressPo : estate.getDetailAddressList()) {
                if (addressPo.getAddressID() == null || addressPo.getAddressID() == 0) {
                    Integer addressId = estateDao.insertEstateAddress(addressPo.getAddress());
                    addressPo.setAddressID(addressId);
                }
            }
        }
        Integer result = 0;
        try {
            if (estateDao.containsEstateAdditionInfo(estate.getEstateID()) == 0) {
                estateDao.addEstateAdvantage(estate.getEstateID(), null);
            }
            result = estateDao.updateById(estate);
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        logDetail = logDetailBuilder.toString();
        // 判断功能模块
        FunctionModuleEnum functionModuleEnum = FunctionModuleEnum.EstateManager;
        if (FunctionModuleEnum.EstateFrame.getKey().equals(estate.getOperationSource())) {
            functionModuleEnum = FunctionModuleEnum.EstateFrame;
        } else if (FunctionModuleEnum.BigEstateManager.getKey().equals(estate.getOperationSource())) {
            functionModuleEnum = FunctionModuleEnum.BigEstateManager;
        }
        if (!StringUtils.isEmpty(logDetail)) {
            operationLogService.insert(functionModuleEnum
                    , OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Change,
                    String.format("%s-%s信息变更:<br/>%s", oldEstate.getEstateCode(), oldEstate.getEstateName(), logDetail));
        }
        if (!StringUtils.isEmpty(logDetail2)) {
            operationLogService.insert(functionModuleEnum
                    , OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Change, logDetail2);
        }
        if (!StringUtils.isEmpty(logDetail3)) {
            operationLogService.insert(functionModuleEnum
                    , OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Change, logDetail3);
        }
        if (StringUtils.isNotBlank(stationLog.toString())) {
            operationLogService.insert(functionModuleEnum
                    , OperationItemEnum.Station, OpertionTypeEnum.Change, String.format("楼盘%s--%s-%s:", estate.getEstateCode(), estate.getEstateName(), stationLog.toString()));
        }
        if (estate.getUplinkInfo() == null) {
            estate.setUplinkInfo(new EstateUplinkInfoPo());
        }
        estate.getUplinkInfo().setEstateID(estate.getEstateID());
        Integer infoCount = estateUplinkInfoDao.getCountByEstateId(estate.getEstateID());

        if (infoCount == 0) {
            estateUplinkInfoDao.initUplinkInfo(estate.getEstateID());
        }
        String logUplinkInfoDetail = "";

        EstateUplinkInfoPo newUplinkInfo = estate.getUplinkInfo();
        EstateUplinkInfoPo oldEstateUplinkInfoPo = estateUplinkInfoDao.getByEstateId(oldEstate.getEstateID());

        if (newUplinkInfo.getNetworkArray() != null) {
            newUplinkInfo.setNetwork(newUplinkInfo.getNetworkArray().stream().map(String::valueOf).collect(Collectors.joining(",")));
        }
        result = estateUplinkInfoDao.updateById(newUplinkInfo);
        // 楼盘基础设施比较
        String uplinkInfoResult = estateUplinkInfoPocompareUtils.compare(oldEstateUplinkInfoPo, newUplinkInfo);
        if (StringUtils.isNotBlank(uplinkInfoResult)) {
            logUplinkInfoDetail = String.format("%s修改楼盘附加工商写字楼信息：%s",
                    estate.getEstateCode(), uplinkInfoResult);
        }
        if (StringUtils.isNotBlank(logUplinkInfoDetail)) {
            operationLogService.insert(functionModuleEnum
                    , OperationItemEnum.Estate, OpertionTypeEnum.Change, logUplinkInfoDetail);
        }

        //ccai日志
        ccaiUpdateDao.addEstateChange(estate, oldEstate);
        return result > 0;
    }


    /**
     * 根据楼盘id 获取楼盘信息
     */
    public EstatePo getEstateById(GetEstateByIdRequest request) {
        if (request.getEstateId() == null || request.getEstateId() <= 0) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstatePo estate = estateDao.getById(request.getEstateId());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        estate.setPropertyUsages(estateDao.getPropertyUsagesByEstateId(estate.getEstateID()));
        estate.setDefaultImg(estateDao.getDefaultEstateImgByEstateId(estate.getEstateID()));
        //将栋座下的学校添加到楼盘
        estate.setEstateSchools(getEstateSchool(request.getEstateId(), true));
        if (estate.getEstateSchools() == null) {
            estate.setEstateSchools(new ArrayList<>());
        }
        estate.setSchoolIds(estate.getEstateSchools().stream()
                .map((x) -> x.getSchoolID()).distinct()
                .collect(Collectors.toList()));
        List<EstateStationPo> estateStationPos = estateDao.getEstateStationByEstateId(estate.getEstateID());
        // begin 需要知道地铁线路对应的所有站点信息
        if (!CollectionUtils.isEmpty(estateStationPos)) {
            StationCriteria stationCriteria = new StationCriteria();
            stationCriteria.setPageIndex(1);
            stationCriteria.setPageSize(100);
            estateStationPos.stream().forEach(estateStationPo -> {
                stationCriteria.setLineId(estateStationPo.getLineID());
                PageInfo<StationPo> stationPos = stationDao.searchStation(stationCriteria);
                estateStationPo.setStationOptions(stationPos.getList());
            });
        }
        // end
        estate.setEstateStations(estateStationPos);
        estate.setEstatePeerCompanyEstates(estateDao.getPeerCompanyByEstateId(estate.getEstateID()));
        //获取地址信息
        List<Integer> estateIds = new ArrayList<>();
        estateIds.add(estate.getEstateID());
        estate.setDetailAddressList(estateDao.getEstateAddressByIds(estateIds));
        //获取产权性质
        estate.setPropertyRightList(estateDao.getPropertyRightByEstateId(estate.getEstateID()));
        // 查询关联楼盘 用于前端展示,大盘数据关注子盘信息，子盘信息关注大盘信息，逻辑处理
        int isBigEstate = estate.isBigEstate ? 1 : 0;
        if (isBigEstate == 0 && ObjectUtils.isEmpty(estate.getParentEstateID())) {
            // 该楼盘为子盘并且父楼盘ID为null，则没有关联楼盘信息
            estate.setSubEstateInfo(null);
        } else {
            estate.setSubEstateInfo(estateDao.getSubEstateByParentId(estate.getEstateID(), estate.getParentEstateID(), isBigEstate));
        }
        if (estate.getRoomNoRule() != null && estate.getRoomNoRule() > 0) {
            EnumItemPo enumItemPo = enumItemDao.getById(estate.getRoomNoRule());
            if (ObjectUtils.isNotEmpty(enumItemPo)) {
                estate.setRoomNoRuleName(enumItemPo.getItemName());
            }
            EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
            roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
            List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
            if (!CollectionUtils.isEmpty(roomNoRuleListEnumItem)) {
                List<String> roomNoRuleItem = roomNoRuleListEnumItem.stream()
                        .filter((x) -> x.getItemID().equals(estate.getRoomNoRule()))
                        .map((y) -> y.getItemValue())
                        .collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(roomNoRuleItem)) {
                    //房号规则 正则表达式
                    estate.setHouseRoomNoRule(roomNoRuleItem.get(0));
                }
            }
        }

        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
        Integer buildingTypeItemId = 0;
        if (!CollectionUtils.isEmpty(listEnumItem)) {
            List<Integer> enumItems = listEnumItem.stream()
                    .filter((x) -> x.getItemName().equals(StringConstants.ZHU_ZHAI))
                    .map((y) -> y.getItemID())
                    .collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(enumItems)) {
                buildingTypeItemId = enumItems.get(0);
            }
        }
        BuildingCriteria searchBuilding = new BuildingCriteria();
        searchBuilding.setEstateID(estate.getEstateID());
        List<BuildingPo> bulidings = buildingDao.searchBuildingByEstateId(searchBuilding);
        estate.setLockFlag(false);
        //判断所有栋座（住宅）是否存在不能禁增、禁删、禁增的状态，存在则置null，便于前端清洗后锁定置不可用状态
        for (BuildingPo building : bulidings) {
            if (building.getDenyAdd() != null && building.getDenyDelete() != null) {
                if (building.getBuildingType() != null &&
                        building.getBuildingType().equals(buildingTypeItemId) &&
                        ((building.getDenyAdd() != null && !building.getDenyAdd())
                                || (building.getDenyDelete() != null && !building.getDenyDelete()))) {
                    estate.setLockFlag(null);
                    break;
                }
            }

        }

        // AMAX-1468 竣工年份处理 筛选 、转成字符串、 去重、排序 并用“、”拼接
        if (CollectionUtil.isNotEmpty(bulidings)) {
            String completedYearStr = bulidings.stream().filter(building -> building.getCompleteYear() != null)
                    .map(building -> DateUtil.format(building.getCompleteYear(), "yyyy"))
                    .distinct()
                    .sorted(Comparator.comparing(Integer::new))
                    .collect(Collectors.joining("、"));
            estate.setCompletedYearStr(completedYearStr);
        }
        //工商铺附加信息
        estate.setUplinkInfo(estateUplinkInfoDao.getByEstateId(estate.getEstateID()));
        return estate;
    }

    /**
     * 批量转移楼盘区域
     */
    public Boolean transferEstate(TransferEstateRequest request) {

        if (request.getGscopeID() == null || request.getGscopeID() == 0 || CollectionUtils.isEmpty(request.getIds())) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateIDs(request.getIds());

        List<EstatePo> estates = estateDao.searchByEstateCode(estateCriteria);
        if (CollectionUtils.isEmpty(estates)) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        GscopePo gscope = gscopeDao.getById(request.getGscopeID());
        if (gscope == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }

        List<String> logList = new ArrayList<>();
        estates.forEach((e) -> {
            String logDetail = String.format("转移楼盘%s-%s的所属住宅片区、板块：%s、%s→%s、%s<br/>",
                    e.getEstateCode(), e.getEstateName(), e.getZoneName(), e.getGscopeName(), e.getZoneName(), gscope.getGscopeName());
            logList.add(logDetail);
        });
        Integer result = estateDao.transferEstate(request.getIds(), request.getGscopeID());
        if (result > 0) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Estate, OpertionTypeEnum.Change, logList);

        }
        return result > 0;
    }

    /**
     * 判断楼盘是否存在 存在true  不存在false
     */
    public Boolean existsEstate(ExistsEstateRequest request) {
        Integer result = estateDao.existsEstate(request.getCityID(), request.getDistrictID(), request.getEstateName(), request.getEstateID(), request.getIsBigEstate());
        return result > 0;
    }

    /**
     * 根据线路id和站点id获取楼盘id
     */
    public List<Integer> estateLine(EstateLineRequest request) {
        List<Integer> esatateIds = new ArrayList<>();
        List<EstateStationPo> result = estateDao.getEstateStationByLineId(request.getLineID(), request.getStationID());
        if (CollectionUtils.isEmpty(result)) {
            return esatateIds;
        }
        result.forEach((x) -> {
            if (!esatateIds.contains(x.getEstateID())) {
                esatateIds.add(x.getEstateID());
            }
        });
        return esatateIds;
    }

    /**
     * 删除楼盘
     */
    public Boolean deleteEstate(DeleteEstateRequest request) {

        if (CollectionUtils.isEmpty(request.getIds())) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstateCriteria search = new EstateCriteria();
        search.setEstateIDs(request.getIds());
        List<EstatePo> estates = estateDao.searchByEstateCode(search);
        BuildingCriteria buildingCriteria = new BuildingCriteria();
        buildingCriteria.setIncludedEstateId(request.getIds());
        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(buildingCriteria);
        if (!CollectionUtils.isEmpty(buildings)) {
            throw new RuntimeException(ResultCode.EstateHasBuilding.getCode().toString());
        }
        Integer result = estateDao.deleteEstate(request.getIds());
        if (result > 0) {
            //操作日志
            // 删除楼盘【楼盘编号】楼盘名称  例：删除楼盘BJ01010联合大厦
            List<String> logList = new ArrayList<>();
            if (!CollectionUtils.isEmpty(estates)) {
                estates.forEach((x) -> {
                    String logDetail = String.format("删除楼盘：%s-%s<br/>", x.getEstateCode(), x.getEstateName());
                    logList.add(logDetail);
                });
            }
            if (logList.size() > 0) {
                operationLogService.batchInsert("EstateFrame".equals(request.getOperationSource()) ? FunctionModuleEnum.EstateFrame : FunctionModuleEnum.EstateManager
                        , OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Delete, logList);
            }
        }

        return result > 0;
    }

    /**
     * 批量添加小区 栋座图片
     */
    public Boolean addEstateImg(AddEstateImgRequest request) {
        if (request.getEstateId() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        Integer result = estateDao.batchInsertEstateImg(request.getEstateId(), request.getImageType(), request.getEstateImgs());
        EstatePo estatePo = estateDao.getById(request.getEstateId());
        EnumCriteria criteria = new EnumCriteria();
        criteria.setEnumID(request.getImageType());
        List<EnumPo> enumPos = enumDao.searchByCriteria(criteria);
        boolean bo = request.getEstateImgs().stream().filter(e -> Objects.equals(e.getEstateImgID(), 0L)).findAny().isPresent();
        String logDetail = String.format("%s：%s-%s<br/>", bo ? "新增" : "编辑", estatePo.getEstateName(), enumPos.get(0).getEnumDescription());
        operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateImage,
                bo ? OpertionTypeEnum.Add : OpertionTypeEnum.Change, logDetail);
        return result > -1;
    }

    /**
     * 替换现有户型图 图片
     */
    public Boolean addHouseTypeImg(AddHouseTypeImgRequest request) {
        if (request.getEstateId() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        // 查找正在使用的户型图
        List<Long> inUseHouseTypeImgs = estateDao.getInUseHouseTypeImgByEstateId(request.getEstateId());
        List<Long> intersect = request.getHouseTypeImgs().stream().map((x) -> x.getHouseTypeImgID()).collect(Collectors.toList());
        // 如果替换的户型图不包含所正在使用的户型图ID, 抛出户型图正在使用业务异常
        if (!intersect.containsAll(inUseHouseTypeImgs)) {
            throw new RuntimeException(ResultCode.EstateHouseTypeImgsInUse.getCode().toString());
        }
        boolean bo = request.getHouseTypeImgs().stream().filter(h -> Objects.equals(h.getHouseTypeImgID(), 0L)).findAny().isPresent();
        Integer result = estateDao.batchInsertHouseTypeImg(request.getEstateId(), request.getHouseTypeImgs());
        EstatePo estatePo = estateDao.getById(request.getEstateId());
        String logDetail = String.format("%s: %s-%s<br/>", bo ? "新增" : "编辑", estatePo.getEstateName(), "户型图");
        operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateImage,
                bo ? OpertionTypeEnum.Add : OpertionTypeEnum.Change, logDetail);
        return result > -1;
    }

    /**
     * 添加户型图 图片
     */
    public Boolean addSingleHouseTypeImg(AddSingleHouseTypeImgRequest request) {
        if (request.getHouseTypeImg().getEstateID() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        List<HouseTypeImgPo> imgPos = estateDao.getHouseTypeImgByEstateId(request.getHouseTypeImg().getEstateID());
//        if (imgPos.stream().anyMatch(h -> h.getHouseTypeName().equals(request.getHouseTypeImg().getHouseTypeName()))) {
//            throw new RuntimeException(ResultCode.EstateExistsHouseTypeImgs.getCode().toString());
//        }
        imgPos.add(request.getHouseTypeImg());
        Integer result = estateDao.batchInsertHouseTypeImg(request.getHouseTypeImg().getEstateID(), imgPos);

        EstatePo estatePo = estateDao.getById(request.getHouseTypeImg().getEstateID());
        operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateImage, OpertionTypeEnum.Add,
                String.format("添加户型图 ：%s-%s", estatePo.getEstateName(), "户型图"));
        return result > -1;
    }

    public Boolean addSingleEstateImg(AddSingleEstateImgRequest request) {
        if (request.getEstateImg() == null || request.getEstateImg().getEstateID() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        GetEstateImgReguest imgRequest = new GetEstateImgReguest();
        imgRequest.setEstateId(request.getEstateImg().getEstateID());
        List<EstateImgPo> imgPos = estateDao.getEstateImgByEstateId(imgRequest);
        imgPos.add(request.getEstateImg());
        Integer result = estateDao.batchInsertEstateImg(request.getEstateImg().getEstateID(), request.estateImg.getImgType(), imgPos);

        EstatePo estatePo = estateDao.getById(request.getEstateImg().getEstateID());
        EnumCriteria criteria = new EnumCriteria();
        criteria.setEnumID(request.getEstateImg().getImgType());
        List<EnumPo> enumPos = enumDao.searchByCriteria(criteria);
        operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateImage, OpertionTypeEnum.Add,
                String.format("添加楼盘图片: %s-%s", estatePo.getEstateName(), enumPos.get(0).getEnumDescription()));

        return result > -1;
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    public List<EstateImgPo> getEstateImg(GetEstateImgReguest request) {
        return estateDao.getEstateImgByEstateId(request);
    }

    /**
     * 根据楼盘id获取户型图
     */
    public List<HouseTypeImgPo> getHouseTypeImg(GetHouseTypeImgReguest request) {
        if (request.getEstateId() == null || request.getEstateId() == 0) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        return estateDao.getHouseTypeImgByEstateId(request.getEstateId());
    }

    /**
     * 根据EstaeKeyId 获取estateid
     */
    public EstateMappingPlusIDPo estateKeyId(EstateKeyIdRequest request) {
        if (request.getEstateKeyId() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        UUID uuid = null;
        try {
            uuid = UUID.fromString(request.getEstateKeyId());
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        return estateDao.getOrmEstateId(request.getEstateKeyId());
    }

    /**
     * 设置楼盘Public
     */
    public Boolean setEstatePublicState(SetEstatePublicStateRequest request) {
        if (request.getEstateIds() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateIDs(request.getEstateIds());
        List<EstatePo> estateDbs = estateDao.searchByEstateCode(estateCriteria);
        if (CollectionUtils.isEmpty(estateDbs)) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        estateDbs = estateDbs.stream().filter((x) -> !x.getIsPublic().equals(request.getIsPublic())).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(estateDbs)) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        List<Integer> estateIds = estateDbs.stream().map(x -> x.getEstateID()).collect(Collectors.toList());
        int result = estateDao.setEstatePublicState(estateIds, request.getIsPublic());
        if (result > 0) {
            List<String> logs = new ArrayList<>();
            estateDbs.forEach((x) -> {
                logs.add(String.format("%s-%s公共盘：%s→%s<br/>", x.getEstateCode(), x.getEstateName(), x.getIsPublic() ? "是" : "否", request.getIsPublic() ? "是" : "否"));
            });
            operationLogService.batchInsert(FunctionModuleEnum.EstateManager, OperationItemEnum.Estate, OpertionTypeEnum.Change, logs);
        }
        return result > 0;
    }

    public Boolean setMarketLevelToThreeByEstateId(SetMarketLevelToThreeByEstateIdRequest request) {
        if (request.getEstateIds() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateIDs(request.getEstateIds());
        List<EstatePo> estateDbs = estateDao.searchByEstateCode(estateCriteria);
        estateDbs = estateDbs.stream().filter((x) -> !Objects.equals(x.getMarketLevel(), 2)).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(estateDbs)) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        List<Integer> estateIds = estateDbs.stream().map(x -> x.getEstateID()).collect(Collectors.toList());
        List<Integer> result = estateDao.setMarketLevelToThreeByEstateId(estateIds);
        if (result.size() > 0) {
            List<String> logs = new ArrayList<>();
            estateDbs.forEach((x) -> {
                logs.add(String.format("%s-%s：楼盘变更为二手楼盘。<br/>", x.getEstateCode(), x.getEstateName()));
            });
            operationLogService.batchInsert(FunctionModuleEnum.EstateManager, OperationItemEnum.Estate, OpertionTypeEnum.Change, logs);
        }
        return CollectionUtils.isEmpty(result) ? false : true;
    }


    public String checkImportEstate(CheckImportEstateReguest request) {
        if (CollectionUtils.isEmpty(request.getEstatePos())) {
            return ResultCode.EstateImportNoData.getMessage();
        }
        if (request.getEstatePos().size() > 5000) {
            return ResultCode.EstateImportMaxData.getMessage();
        }
        return estateDao.checkImportEstate(request.getEstatePos());
    }

    private static final Object o = new Object();

    /**
     * 导入楼盘 ImportEstate
     */
    public ImportEstateResult importEstate(ImportEstateReguest request) {
        if (CollectionUtils.isEmpty(request.getEstatePos())) {
            throw new RuntimeException(ResultCode.EstateImportNoData.getCode().toString());
        }
        if (request.getEstatePos().size() > 5000 || request.getEstatePos().size() <= 0) {
            throw new RuntimeException(ResultCode.EstateImportMaxData.getCode().toString());
        }

        List<String> estateCodes = new ArrayList<>();
        for (ImportEstatePo po : request.getEstatePos()) {
            if (!estateCodes.contains(po.getEstateCode())) {
                estateCodes.add(po.getEstateCode());
            }
        }
        ImportEstateResult ret = new ImportEstateResult();
        //查询导入楼盘中所有存在的楼盘数据
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateCodes(estateCodes);
        List<EstatePo> estates = estateDao.searchByEstateCode(estateCriteria);

        if (CollectionUtils.isEmpty(estates)) {
            throw new RuntimeException(ResultCode.EstateImportNoData.getCode().toString());
        }
        List<RecycleBinPo> houses = new ArrayList<>();
        //根据楼盘id 查询栋座信息
        BuildingCriteria buildingCriteria = new BuildingCriteria();
        buildingCriteria.setIncludedEstateId(estates.stream().map(x -> x.getEstateID()).collect(Collectors.toList()));

        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(buildingCriteria);

        if (!CollectionUtils.isEmpty(buildings)) {
            {
                //根据楼盘id集合 栋座id集合查询回收站房间信息
                houses = recycleBinDao.searchByEstateIdListAndBuildingIdList(
                        buildingCriteria.getIncludedEstateId(),
                        buildings.stream().map(x -> x.getBuildingID()).collect(Collectors.toList()));
            }
        }
        ret.setErrorData(new ArrayList<>());
        int i = 0;
        for (ImportEstatePo po : request.getEstatePos()) {
            i++;
            if (ret.getErrorData().size() >= 15) {
                break;
            }
            ImportEstateErrorData errorData = new ImportEstateErrorData();
            errorData.setLineNo(i + 1);
            errorData.setEstateCode(po.getEstateCode());
            errorData.setEstateName(po.getEstateName());
            errorData.setBuildingName(po.getBuildingName());
            errorData.setHouseNo(po.getHouseNo());
            errorData.setFloor(po.getFloor());
            errorData.setFloorAll(po.getFloorAll());
            errorData.setSquare(po.getSquare());
            errorData.setInsideSquare(po.getInsideSquare());
            if (StringUtils.isEmpty(po.getEstateCode())
                    || StringUtils.isEmpty(po.getEstateName())
                    || StringUtils.isEmpty(po.getBuildingName())
                    || StringUtils.isEmpty(po.getHouseNo())
                    || po.getFloor() == null
                    || po.getFloorAll() == null
                    || po.getInsideSquare() == null
                    || po.getSquare() == null) //非空验证
            {
                if (StringUtils.isEmpty(po.getEstateCode())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.EstateNoNull);
                } else if (StringUtils.isEmpty(po.getEstateName())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.EstateNameNull);
                } else if (StringUtils.isEmpty(po.getBuildingName())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.BuildingNameNull);
                } else if (StringUtils.isEmpty(po.getHouseNo())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.HouseNoNull);
                } else if (StringUtils.isEmpty(po.getFloor())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.FloorNull);
                } else if (StringUtils.isEmpty(po.getFloorAll())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.FloorAllNull);
                } else if (StringUtils.isEmpty(po.getSquare())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.SquareNull);
                } else if (StringUtils.isEmpty(po.getInsideSquare())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.InsideSquareNull);
                }
                ret.getErrorData().add(errorData);
            } else {
                //是否存在回收站中
                for (RecycleBinPo house : houses) {
                    if (house.getRoomNo().trim().toUpperCase(Locale.ROOT).equals(po.getHouseNo().trim().toUpperCase(Locale.ROOT))
                            && house.getEstateCode().equals(po.getEstateCode()) && house.getBuildingName().equals(po.getBuildingName())) {
                        errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.HouseNoNotMatch);
                        ret.getErrorData().add(errorData);
                    }
                    if (ret.getErrorData().size() >= 15)
                        break;
                }
                if (ret.getErrorData().size() >= 15) {
                    break;
                }
                try {
                    int floor = Integer.parseInt(po.getFloor());
                    if (floor > 999 || floor < -99) {
                        errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.FloorNotInRange);
                        ret.getErrorData().add(errorData);
                    }
                } catch (Exception exception) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.FloorNotANumber);
                    ret.getErrorData().add(errorData);
                }
                try {
                    int floorAll = Integer.parseInt(po.getFloorAll());
                    if (floorAll > 999 || floorAll <= 0) {
                        errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.FloorAllNotInRange);
                        ret.getErrorData().add(errorData);
                    }
                } catch (Exception exception) {

                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.FloorAllNotANumber);
                    ret.getErrorData().add(errorData);
                }
                try {
                    BigDecimal square = new BigDecimal(po.getSquare());
                } catch (Exception exception) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.SquareNotANumber);
                    ret.getErrorData().add(errorData);
                }
                try {
                    BigDecimal insideSquare = new BigDecimal(po.getInsideSquare());
                } catch (Exception exception) {

                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.InsideSquareNotANumber);
                    ret.getErrorData().add(errorData);
                }
                //楼盘是否存在验证
                List<EstatePo> estate = estates.stream().filter(x -> x.getEstateCode().equals(po.getEstateCode())
                        && x.getEstateName().equals(po.getEstateName())).collect(Collectors.toList());
                if (CollectionUtils.isEmpty(estate)) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.EstateNotExist);
                    ret.getErrorData().add(errorData);
                }
                //楼盘名称是否相同
                if (!estate.get(0).getEstateName().equals(po.getEstateName())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.EstateNameNotMatch);
                    ret.getErrorData().add(errorData);
                }
                if (Objects.equals(estate.get(0).getMarketLevel(), MarketLevelEnum.XinFang.getValue())) {
                    errorData.setImportEstateErrorType(ImportEstateErrorTypeEnum.NewPropDisableImport);
                    ret.getErrorData().add(errorData);
                }
            }

            //错误数据达到15条直接返回
            if (ret.getErrorData().size() == 15) {
                break;
            }
        }


        OperateResult result = new OperateResult();
        if (ret.getErrorData().size() > 0) {
            result.setFaildReason("导入的楼盘数据存在错误数据");
            result.setResult(false);
            ret.setOperateResult(result);
            return ret;
        }
        synchronized (o) //其他人导入必须等第一个人导入完毕
        {
            List<String> logDetail = estateDao.importEstate(request.getEstatePos());
            //写日志
            if (!logDetail.isEmpty()) {
                operationLogService.batchInsert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateImportInfo, OpertionTypeEnum.Change, logDetail);
            }
        }
        result.setResult(true);
        ret.setOperateResult(result);
        return ret;
    }

    /**
     * 根据小区ID获取学校列表
     */
    public List<EstateSchoolPo> getEstateSchoolByEstateId(GetEstateSchoolByEstateIdRequest request) {
        return getEstateSchool(request.getEstateId(), false);
    }

    public Boolean editEstateSchools(EditEstateSchoolRequest request) {
        if (request.getEstateId() == null || request.getSchoolIds() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        try {
            estateDao.editEstateSchools(request.getEstateId(), request.getSchoolIds());
            StringBuilder schoolIds = new StringBuilder();
            request.getSchoolIds().forEach(x -> {
                schoolIds.append(x.toString() + ",");
            });
            //写日志
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.SchoolInfo,
                    OpertionTypeEnum.Change, String.format("编辑楼盘学校。<br/> 楼盘ID： %s<br/>学校ID： %s", request.getEstateId(), schoolIds.toString()));

        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return true;
    }

    public Boolean addEstateSchools(AddEstateSchoolRequest request) {
        if (request.getEstateId() == null || request.getSchoolIds() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        try {
            List<EstateSchoolPo> schools = getEstateSchool(request.getEstateId(), false);
            StringBuilder schoolIdLogs = new StringBuilder();
            List<Integer> schoolIds = schools.stream()
                    .map((x) -> x.getSchoolID())
                    .collect(Collectors.toList());
            schoolIds.forEach(x -> {
                request.getSchoolIds().add(x);
                schoolIdLogs.append(x.toString() + ",");
            });
            request.setSchoolIds(request.getSchoolIds().stream().distinct().collect(Collectors.toList()));
            estateDao.editEstateSchools(request.getEstateId(), request.getSchoolIds());

            //写日志
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.SchoolInfo,
                    OpertionTypeEnum.Change, String.format("楼盘ID %s,进行了新增对口学校。<br/>学校I：D %s<br/>", request.getEstateId(), schoolIds.toString()));

        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return true;
    }

    public Boolean deleteEstateSchools(DeleteEstateSchoolRequest request) {
        if (request.getEstateId() == null || request.getSchoolIds() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        try {
            List<EstateSchoolPo> schools = getEstateSchool(request.getEstateId(), false);
            List<Integer> schoolIds = schools.stream()
                    .map((x) -> x.getSchoolID())
                    .collect(Collectors.toList());
            StringBuilder schoolIdLogs = new StringBuilder();
            request.getSchoolIds().forEach(x -> {
                schoolIds.remove(x);
                schoolIdLogs.append(x.toString() + ",");
            });

            request.setSchoolIds(schoolIds.stream().distinct().collect(Collectors.toList()));
            estateDao.editEstateSchools(request.getEstateId(), request.getSchoolIds());
            //写日志
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.SchoolInfo,
                    OpertionTypeEnum.Delete, String.format("删除楼盘学校 楼盘ID %s<br/>学校ID： %s<br/>", request.getEstateId(), schoolIds.toString()));

        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return true;
    }

    private List<EstateSchoolPo> getEstateSchool(Integer estateId, Boolean containsBuildingSchool) {
        List<EstateSchoolPo> schools = schoolDao.getEstateSchoolByEstateId(estateId);
        if (schools == null) {
            schools = new ArrayList<>();
        }
        if (containsBuildingSchool == null || !containsBuildingSchool) {
            return schools;
        }

        List<BuildingSchoolPo> tempSchools = schoolDao.getBuildingSchoolByEstateId(estateId);
        if (!CollectionUtils.isEmpty(tempSchools)) {
            for (BuildingSchoolPo buildingSchoolPo : tempSchools) {
                if (schools.stream().filter(x -> x.getSchoolID().equals(buildingSchoolPo.getSchoolID())).count() <= 0) {
                    EstateSchoolPo schoolPo = new EstateSchoolPo();
                    BeanUtils.copyProperties(buildingSchoolPo, schoolPo);
                    schools.add(schoolPo);
                }
            }
        }
        return schools;
    }

    /**
     * 获取楼盘文书
     */
    public List<EstateFilePo> getAllEstateFileByEstateId(GetAllEstateFileRequest request) {
        if (request.getEstateID() == null) {
            return new ArrayList<>();
        }
        return estateDao.getAllEstateFileByEstateId(request.getEstateID());
    }

    /**
     * 删除楼盘文书
     */
    public Boolean deleteEstateFile(DeleteEstateFileRequest request) {
        if (request.getEstateFileID() == null) {
            return false;
        }

        try {
            int result = estateDao.deleteEstateFile(request.getEstateFileID());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateFile, OpertionTypeEnum.Delete, "删除楼盘文书：" + request.getEstateFileID().toString());
            return result > 0;
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    /**
     * 添加楼盘文书
     */
    public Boolean addEstateFile(AddEstateFileRequest request) {
        if (request.getEstateFilePo() == null) {
            return false;
        }
        try {
            int result = estateDao.addEstateFile(request.getEstateFilePo());

            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateFile, OpertionTypeEnum.Add, String.format("新增楼盘文书%s %s", request.getEstateFilePo().getEstateID(), request.getEstateFilePo().getFileTitle()));
            return result > 0;
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    /**
     * 添加/修改楼盘优势
     */
    public Boolean addOrUpdateEstateAdvantage(AddOrUpdateEstateAdvantageRequest request) {
        if (request.getEstateId() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        int result = 0;
        if (estateDao.containsEstateAdditionInfo(request.getEstateId()) > 0) {
            result = estateDao.updateEstateAdvantage(request.getEstateId(), request.getEstateAdvantage());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateAdvantage, OpertionTypeEnum.Add, String.format("新增楼盘优势 %s", request.getEstateId()));

        } else {
            result = estateDao.addEstateAdvantage(request.getEstateId(), request.getEstateAdvantage());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.EstateAdvantage, OpertionTypeEnum.Change, String.format("修改楼盘优势 %s", request.getEstateId()));
        }
        return result > 0;
    }

    /**
     * 获取楼盘优势
     */
    public String getEstateAdvantage(GetEstateAdvantageRequest request) {
        if (request.getEstateId() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        return estateDao.getEstateAdvantage(request.getEstateId());
    }

    /**
     * 编辑行家楼盘
     */
    public Boolean EditPeerCompanyEstateById(EditPeerCompanyEstateRequest request) {
        if (request == null || request.getEstateID() <= 0) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstatePo oldEstate = estateDao.getById(request.getEstateID());
        if (oldEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        String logDetail = "";
        // 改为StringBuilder 避免String字符串频繁拼接浪费内存空间
        StringBuilder logDetailBuilder = new StringBuilder(400);
        // 获取其他变更日志
        this.getPeerCompanyEstateChangeLog(request.getEstatePeerCompanyEstates(), request.getEstateID(), logDetailBuilder);
        Integer result = 0;
        try {
            result = estateDao.updatePeerCompanyEstateById(request.getEstateID(), request.getEstatePeerCompanyEstates());
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        logDetail = logDetailBuilder.toString();
        // 判断功能模块
        FunctionModuleEnum functionModuleEnum = FunctionModuleEnum.EstateFrame;
        if (!StringUtils.isEmpty(logDetail)) {
            operationLogService.insert(functionModuleEnum
                    , OperationItemEnum.EstateBaseInfo, OpertionTypeEnum.Change,
                    String.format("%s-%s信息变更:<br/>%s", oldEstate.getEstateCode(), oldEstate.getEstateName(), logDetail));
        }

        return result > 0;
    }

    /*
     * @Author huzq
     * @Description  数据对比，组装变更记录
     * @Date 14:58 2022/8/23
     * @Param [newEstate, oldEstate, logDetailBuilder]
     * @return void
     **/
    private void getChangeLog(EstatePo newEstate, EstatePo oldEstate, StringBuilder logDetailBuilder) {
        Integer estateID = newEstate.getEstateID();

        BusinessDistrictPo businessDistrictPo = null;
        if (serviceAppConfig.isShenZhen()) {
            if (oldEstate.getBusinessDistrictID() != null && oldEstate.getBusinessDistrictID() != 0) {
                businessDistrictPo = businessDistrictDao.getById(oldEstate.getBusinessDistrictID());
            }
        }

        if (oldEstate.getDistrictID() != null && !com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getDistrictID(), newEstate.getDistrictID())) {
            DistrictPo newdistrict = districtDao.getById(newEstate.getDistrictID());
            if (newdistrict == null) {
                throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
            }
            DistrictPo district = districtDao.getById(oldEstate.getDistrictID());
            String districtName = district != null ? district.getDistrictName() : "";
            logDetailBuilder.append(String.format("行政区名称：%s→%s<br/>", districtName, newdistrict.getDistrictName()));
        }
        if (serviceAppConfig.isShenZhen()) {
            if (!com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getBusinessDistrictID(), newEstate.getBusinessDistrictID())) {
                BusinessDistrictPo newdistrict = null;
                if (newEstate.getBusinessDistrictID() != null && newEstate.getBusinessDistrictID() != 0) {
                    newdistrict = businessDistrictDao.getById(newEstate.getBusinessDistrictID());
                    if (newdistrict == null) {
                        throw new RuntimeException(ResultCode.BusinessDistrictNotFound.getCode().toString());
                    }
                }
                String districtName = businessDistrictPo != null ? businessDistrictPo.getBusinessDistrictName() : "";
                logDetailBuilder.append(String.format("住宅战区(城区)名称：%s→%s<br/>", districtName, newdistrict == null ? "" : newdistrict.getBusinessDistrictName()));
            }
        }
        if (oldEstate.getZoneID() != null && !com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getZoneID(), newEstate.getZoneID())) {
            BusinessZonePo newzone = null;
            if (newEstate.getZoneID() != null && newEstate.getZoneID() != 0) {
                newzone = zoneDao.getById(newEstate.getZoneID());
                if (newzone == null) {
                    throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
                }
            }
            BusinessZonePo zone = zoneDao.getById(oldEstate.getZoneID());
            String zoneName = zone != null ? zone.getZoneName() : "";
            logDetailBuilder.append(String.format("住宅片区(片区)：%s→%s<br/>", zoneName, newzone == null ? "" : newzone.getZoneName()));
        }
        if (oldEstate.getGscopeID() != null && !com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getGscopeID(), newEstate.getGscopeID())) {
            GscopePo newgscope = gscopeDao.getById(newEstate.getGscopeID());
            if (newgscope == null) {
                throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
            }
            GscopePo gscope = gscopeDao.getById(oldEstate.getGscopeID());
            String gscopeName = gscope != null ? gscope.getGscopeName() : "";
            logDetailBuilder.append(String.format("板块：%s→%s<br/>", gscopeName, newgscope.getGscopeName()));
        }
        if (oldEstate.getStreetID() != null && !com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getStreetID(), newEstate.getStreetID())) {
            StreetPo streetPo = null;
            if (newEstate.getStreetID() != null && newEstate.getStreetID() != 0) {
                streetPo = streetDao.getById(newEstate.getStreetID());
                if (streetPo == null) {
                    throw new RuntimeException(ResultCode.StreetNotFound.getCode().toString());
                }
                StreetPo oldStreetPo = streetDao.getById(oldEstate.getStreetID());
                String streetName = oldStreetPo != null ? oldStreetPo.getStreetName() : "";
                logDetailBuilder.append(String.format("街道：%s→%s<br/>", streetName, streetPo.getStreetName()));
            }
        }
        // 工商铺战区
        if (serviceAppConfig.isShenZhen()) {
            if (!com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getShopDistrictID(), newEstate.getShopDistrictID())) {
                String newName = "";
                String oldName = "";
                if (newEstate.getShopDistrictID() != null) {
                    ShopDistrictPo newPo = shopDistrictDao.getById(newEstate.getShopDistrictID());
                    newName = newPo == null ? "" : newPo.getShopDistrictName();
                }
                if (oldEstate.getShopDistrictID() != null) {
                    ShopDistrictPo oldPo = shopDistrictDao.getById(oldEstate.getShopDistrictID());
                    oldName = oldPo == null ? "" : oldPo.getShopDistrictName();
                }
                logDetailBuilder.append(String.format("工商铺战区：%s→%s<br/>", oldName, newName));
            }
        }
        // 工商铺片区
        if (serviceAppConfig.isShenZhen()) {
            if (!com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getShopZoneID(), newEstate.getShopZoneID())) {
                String newName = "";
                String oldName = "";
                if (newEstate.getShopZoneID() != null) {
                    ShopZonePo newPo = shopZoneDao.getById(newEstate.getShopZoneID());
                    newName = newPo == null ? "" : newPo.getShopZoneName();
                }
                if (oldEstate.getShopZoneID() != null) {
                    ShopZonePo oldPo = shopZoneDao.getById(oldEstate.getShopZoneID());
                    oldName = oldPo == null ? "" : oldPo.getShopZoneName();
                }
                logDetailBuilder.append(String.format("工商铺片区：%s→%s<br/>", oldName, newName));
            }
        }
        // 写字楼战区
        if (serviceAppConfig.isShenZhen()) {
            if (!com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getOfficeDistrictID(), newEstate.getOfficeDistrictID())) {
                String newName = "";
                String oldName = "";
                if (newEstate.getOfficeDistrictID() != null) {
                    OfficeDistrictPo newPo = officeDistrictDao.getById(newEstate.getOfficeDistrictID());
                    newName = newPo == null ? "" : newPo.getOfficeDistrictName();
                }
                if (oldEstate.getOfficeDistrictID() != null) {
                    OfficeDistrictPo oldPo = officeDistrictDao.getById(oldEstate.getOfficeDistrictID());
                    oldName = oldPo == null ? "" : oldPo.getOfficeDistrictName();
                }
                logDetailBuilder.append(String.format("写字楼战区：%s→%s<br/>", oldName, newName));
            }
        }

        // 写字楼片区
        if (serviceAppConfig.isShenZhen()) {
            if (!com.centaline.hdc.utils.ObjectUtils.comapreInteger(oldEstate.getOfficeZoneID(), newEstate.getOfficeZoneID())) {
                String newName = "";
                String oldName = "";
                if (newEstate.getOfficeZoneID() != null) {
                    OfficeZonePo newPo = officeZoneDao.getById(newEstate.getOfficeZoneID());
                    newName = newPo == null ? "" : newPo.getOfficeZoneName();
                }
                if (oldEstate.getOfficeZoneID() != null) {
                    OfficeZonePo oldPo = officeZoneDao.getById(oldEstate.getOfficeZoneID());
                    oldName = oldPo == null ? "" : oldPo.getOfficeZoneName();
                }
                logDetailBuilder.append(String.format("写字楼片区：%s→%s<br/>", oldName, newName));
            }
        }

        // 楼盘框架
        if (FunctionModuleEnum.EstateFrame.getKey().equals(newEstate.getOperationSource())) {
            // 比较物业用途
            this.comparePropertyUsages(estateID, newEstate, logDetailBuilder);
        }
        // 大盘
        else if (FunctionModuleEnum.BigEstateManager.getKey().equals(newEstate.getOperationSource())) {
            // 关联楼盘
            List<Integer> newSubEstateIds = newEstate.getSubEstateIds() != null ? newEstate.getSubEstateIds() : new ArrayList<>();
            int isBigEstate = newEstate.isBigEstate ? 1 : 0;
            List<SimpleEstatePo> subEstateList = estateDao.getSubEstateByParentId(oldEstate.getEstateID(), oldEstate.getParentEstateID(), isBigEstate);
            subEstateList = subEstateList != null ? subEstateList : new ArrayList<>();

            List<Integer> oldSubEstateIds = subEstateList.stream().map(SimpleEstatePo::getEstateID).collect(Collectors.toList());
            if (!CollectionUtil.isEqualList(oldSubEstateIds, newSubEstateIds)) {
                List<EstatePo> newSubEstates = estateDao.getByIds(newSubEstateIds);
                newSubEstates = newSubEstates != null ? newSubEstates : new ArrayList<>();
                logDetailBuilder.append(String.format("关联楼盘：%s→%s<br/>",
                        subEstateList.stream().map(SimpleEstatePo::getEstateName).collect(Collectors.joining(",")),
                        newSubEstates.stream().map(EstatePo::getEstateName).collect(Collectors.joining(",")))
                );
            }
            // 比较物业用途
            this.comparePropertyUsages(estateID, newEstate, logDetailBuilder);
        }
        // 进行数据比较
        String result = compareUtils.compare(oldEstate, newEstate);
        logDetailBuilder.append(result);
    }

    private void getPeerCompanyEstateChangeLog(List<EstatePeerCompanyEstatePo> newPeerCompanyEstates, Integer estateID, StringBuilder logDetailBuilder) {
        //  行家对应楼盘+端口房源
        List<EstatePeerCompanyEstatePo> oldPeerCompanyByEstates = estateDao.getPeerCompanyByEstateId(estateID);
        // 行家对应楼盘
        String oldEstateExpert = "";
        // 端口房源集合
        List<EstatePeerCompanyEstatePo> oldPortConfigurationlist = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(oldPeerCompanyByEstates)) {
            for (EstatePeerCompanyEstatePo estatePeerCompanyEstatePo : oldPeerCompanyByEstates) {
                if ("链家".equals(estatePeerCompanyEstatePo.getItemName())) {
                    oldEstateExpert = estatePeerCompanyEstatePo.getPeerEstate();
                } else {
                    oldPortConfigurationlist.add(estatePeerCompanyEstatePo);
                }
            }
        }

        // 行家对应楼盘
        String newEstateExpert = "";
        // 端口房源集合
        List<EstatePeerCompanyEstatePo> newPortConfigurationlist = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(newPeerCompanyEstates)) {
            for (EstatePeerCompanyEstatePo estatePeerCompanyEstatePo : newPeerCompanyEstates) {
                if ("链家".equals(estatePeerCompanyEstatePo.getItemName())) {
                    newEstateExpert = estatePeerCompanyEstatePo.getPeerEstate();
                } else {
                    newPortConfigurationlist.add(estatePeerCompanyEstatePo);
                }
            }
        }
        // 行家对应楼盘日志
        if (!newEstateExpert.equals(oldEstateExpert)) {
            logDetailBuilder.append(String.format("行家对应楼盘：%s→%s<br/>", oldEstateExpert, newEstateExpert));
        }
        // 端口房源名称日志
        if (CollectionUtil.isNotEmpty(newPortConfigurationlist)) {
            for (EstatePeerCompanyEstatePo newPortConfiguration : newPortConfigurationlist) {
                String newPeerEstate = newPortConfiguration.getPeerEstate();
                if(newPeerEstate==null)
                {
                    newPeerEstate="";
                }
                String oldPeerEstate = "";
                if (CollectionUtil.isNotEmpty(oldPortConfigurationlist)) {
                    for (EstatePeerCompanyEstatePo oldPortConfiguration : oldPortConfigurationlist) {
                        if (newPortConfiguration.getEnumItemID() != null && newPortConfiguration.getEnumItemID().equals(oldPortConfiguration.getEnumItemID())) {
                            oldPeerEstate = oldPortConfiguration.getPeerEstate();
                            continue;
                        }
                    }
                }
                if (!newPeerEstate.equals(oldPeerEstate)) {
                    logDetailBuilder.append(String.format("%s端口房源名称：%s→%s<br/>", newPortConfiguration.getItemName(), oldPeerEstate, newPeerEstate));
                }
            }
        }
    }

    /**
     * 比较物业用途
     *
     * @param estateID
     * @param newEstate
     * @param logDetailBuilder
     */
    private void comparePropertyUsages(Integer estateID, EstatePo newEstate, StringBuilder logDetailBuilder) {
        // 物业用途
        List<EnumItemPo> oldPropertyUsages = estateDao.getPropertyUsagesByEstateId(estateID);
        // 避免为null 报空指针
        oldPropertyUsages = oldPropertyUsages != null ? oldPropertyUsages : new ArrayList<EnumItemPo>();
        // 转成List<String> 进行对比
        List<String> oldPropertyUsagesStr = oldPropertyUsages.stream().map(EnumItemPo::getItemName).collect(Collectors.toList());

        List<EnumItemPo> newPropertyUsages = newEstate.getPropertyUsages() != null ? newEstate.getPropertyUsages() : new ArrayList<EnumItemPo>();
        // 转成List<String> 进行对比
        List<String> newPropertyUsagesStr = newPropertyUsages.stream().map(EnumItemPo::getItemName).collect(Collectors.toList());
        if (!CollectionUtil.isEqualList(oldPropertyUsagesStr, newPropertyUsagesStr)) {
            logDetailBuilder.append(String.format("物业用途：%s→%s<br/>", oldPropertyUsagesStr.toString(), newPropertyUsagesStr.toString()));
        }
    }

    /**
     * 获取指定楼盘地址集合
     */
    public List<EstateAddressPo> getEstateAddressByIds(List<Integer> estateIds) {
        if (CollectionUtils.isEmpty(estateIds)) {
            return new ArrayList<>();
        }
        return estateDao.getEstateAddressByIds(estateIds);
    }

    /**
     * 判断楼盘地址是否存在
     */
    public Integer existEstateAddress(String address) {
        if (StringUtils.isEmpty(address)) {
            throw new RuntimeException(ResultCode.AddressIsEmpty.getCode().toString());
        }
        return estateDao.existEstateAddress(address.trim());
    }

    /**
     * 判断子盘是否使用过该地址
     */
    public Boolean checkSubEstateUseAddress(CheckSubEstateUseAddressRequest request) {

        if (request.getEstateID() == null || request.getAddressID() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstatePo oldEstate = estateDao.getById(request.getEstateID());
        if (oldEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        //当大盘地址删除检查子盘地址
        if (oldEstate.getIsBigEstate() != null && oldEstate.getIsBigEstate()
                && (oldEstate.getParentEstateID() == null || oldEstate.getParentEstateID().equals(0))) {
            List<SimpleEstatePo> simpleEstatePos = estateDao.getSubEstateByParentId(oldEstate.getEstateID(), oldEstate.getParentEstateID(), 1);
            if (!CollectionUtils.isEmpty(simpleEstatePos)) {
                List<Integer> subEstateIds = simpleEstatePos.stream().map(SimpleEstatePo::getEstateID).collect(Collectors.toList());
                List<EstateAddressPo> subOldAddress = estateDao.getEstateAddressByIds(subEstateIds);
                if (!CollectionUtils.isEmpty(subOldAddress)) {
                    EstateAddressPo existAddress = subOldAddress.stream().filter(p -> p.getAddressID().equals(request.getAddressID())).findFirst().orElse(null);
                    if (existAddress != null) {
                        //子盘将Z地址删除，用到则不可删除，提示有自盘使用该地址。
                        Throwable throwable = new Throwable("有子盘【" +
                                simpleEstatePos.stream().filter(p -> p.getEstateID().equals(existAddress.getEstateID())).findFirst().get().getEstateName() +
                                "】使用该地址。");
                        throw new RuntimeException(throwable);
                    }
                }
            }
        }
        return false;
    }

    /**
     * 搜索楼盘地址
     */
    public List<EstateAddressPo> searchEstateAddress(SearchEstateAddressRequest request) {
        if (request.count == null || request.count == 0) {
            request.count = 50;
        }
        EstateAddressCriteria criteria = new EstateAddressCriteria();
        BeanUtils.copyProperties(request, criteria);
        List<EstateAddressPo> poList = estateDao.searchEstateAddress(criteria);
        List<EstateAddressPo> result = new ArrayList<>();
        if (poList != null) {
            for (EstateAddressPo po : poList) {
                if (po.getAddress() != null && result.stream().filter(x -> x.getAddress().equals(po.getAddress())).count() == 0) {
                    result.add(po);
                }
            }
        }
        return result;
    }

    /**
     * 楼盘图片转移
     */
    public Boolean transferEstateImages(TransferEstateImagesRequest request) {
        if (request.getSourceEstateId() == null || request.getSourceEstateId() == 0
                || request.getTargetEstateId() == null || request.getTargetEstateId() == 0
                || CollectionUtils.isEmpty(request.getEnumIdList())) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EnumCriteria enumCriteria = new EnumCriteria();
        enumCriteria.setEnumIdList(request.getEnumIdList());
        List<EnumPo> tempItemPos = enumDao.searchByCriteria(enumCriteria);
        if (CollectionUtils.isEmpty(tempItemPos)) {
            Throwable throwable = new Throwable("找不到楼盘图片类型");
            throw new RuntimeException(throwable);
        }
        EstatePo sourceEstate = estateDao.getById(request.getSourceEstateId());
        if (sourceEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        EstatePo targetEstate = estateDao.getById(request.getSourceEstateId());
        if (targetEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        Integer result = 0;
        Integer resultHouseType = 0;
        //修改楼盘图片转移
        // 4、小区图转移，转出楼盘-小区图-封面，取消设定的封面图标记
        if (!CollectionUtils.isEmpty(tempItemPos)) {
            result = estateDao.transferEstateImages(request.getSourceEstateId(), request.getTargetEstateId(), tempItemPos.stream().map(EnumPo::getEnumID).collect(Collectors.toList()));
        }
        //户型图修改逻辑
        if (request.getTransferHouseType() != null && request.getTransferHouseType()) {
            resultHouseType = estateDao.transferEstateImagesForHouseType(request.getSourceEstateId(), request.getTargetEstateId());
        }
        // 删除【楼盘编号】楼盘栋座单元房间号名称   例;删除 BJ0101联合大厦01栋01单元房间0101
        String logDetail = String.format("【转移图库】%s-%s至%s-%s",
                sourceEstate.getEstateCode(), sourceEstate.getEstateName(), targetEstate.getEstateCode(), targetEstate.getEstateName());

        operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Delete, logDetail);
        return resultHouseType > 0 || result > 0;
    }

    /**
     * 验证户型图是否有房间使用
     */
    public Boolean checkHouseTypeImageUseHouse(CheckHouseTypeImageUseHouseRequest request) {
        if (request.getHouseTypeImgID() == null || request.getHouseTypeImgID() == 0) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        Integer count = estateDao.checkHouseTypeImageUseHouse(request.getHouseTypeImgID());
        return count > 0;
    }


}
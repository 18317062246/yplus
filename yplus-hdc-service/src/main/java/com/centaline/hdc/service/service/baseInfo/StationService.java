package com.centaline.hdc.service.service.baseInfo;

import cn.hutool.core.collection.CollectionUtil;
import com.centaline.hdc.entity.dto.request.station.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.entity.po.baseInfo.LinePo;
import com.centaline.hdc.entity.po.baseInfo.StationPo;
import com.centaline.hdc.entity.po.criteria.StationCriteria;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.DistrictDao;
import com.centaline.hdc.service.dao.baseInfo.GscopeDao;
import com.centaline.hdc.service.dao.baseInfo.LineDao;
import com.centaline.hdc.service.dao.baseInfo.StationDao;
import com.centaline.hdc.utils.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 地铁站服务
 * */
@Service
public class StationService {
    @Autowired
    private StationDao stationDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    @Autowired
    private LineDao lineDao;
    @Autowired
    private DistrictDao districtDao;
    @Autowired
    private GscopeDao gscopeDao;
    /**
     * 根据地铁站ID查找地铁站
     */
    public StationPo getStationById(GetStationByIdRequest request) {
        if (request.getStationId() <= 0)
        {
            throw new RuntimeException(ResultCode.StationNotFound.getCode().toString());
        }
        return stationDao.getById(request.getStationId());
    }

    /**
     * 添加地铁站
     */
    public Integer addStation(AddStationRequest request) {
        CheckStationNameRequest checkStationNameRequest = new CheckStationNameRequest();
        checkStationNameRequest.setLineId(request.getModel().getLineID());
        checkStationNameRequest.setStationId(request.getModel().getStationID());
        checkStationNameRequest.setStationName(request.getModel().getStationName());
        Boolean checkName = stationDao.checkStationNameRequest(checkStationNameRequest);
        if (!checkName){
            throw new RuntimeException(ResultCode.StationExists.getCode().toString());
        }
        StationPo insert = stationDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Station, OpertionTypeEnum.Add,
                String.format("添加地铁站点：%s", insert.getStationName()));
        return insert.getStationID();

    }

    /**
     * 根据ID更新地铁站信息
     */
    public Integer updateStation(UpdateStationRequest request) {
        CheckStationNameRequest checkStationNameRequest = new CheckStationNameRequest();
        checkStationNameRequest.setLineId(request.getModel().getLineID());
        checkStationNameRequest.setStationId(request.getModel().getStationID());
        checkStationNameRequest.setStationName(request.getModel().getStationName());
        Boolean checkName = stationDao.checkStationNameRequest(checkStationNameRequest);
        if (!checkName) {
            throw new RuntimeException(ResultCode.StationExists.getCode().toString());
        }

        StationPo stationInDb = stationDao.getById(request.getModel().getStationID());
        if (stationInDb == null) {
            throw new RuntimeException(ResultCode.StationExists.getCode().toString());
        }
        if (stationInDb.getUpdateTime() != null && stationInDb.getUpdateTime().getTime() > request.getModel().getUpdateTime().getTime()) {
            throw new RuntimeException(ResultCode.StationOutofDate.getCode().toString());
        }
        Integer integer = stationDao.updateById(request.getModel());
        StringBuilder logdetail = new StringBuilder();

        if (!request.getModel().getStationName().equals(stationInDb.getStationName())) {
            logdetail.append(String.format("地铁站点名称：%s→%s<br/>", stationInDb.getStationName(), request.getModel().getStationName()));
        }
        if (!ObjectUtils.comapreInteger(request.getModel().getLineID(), stationInDb.getLineID())) {
            LinePo newLine = lineDao.getById(request.getModel().getLineID());
            LinePo oldLine = lineDao.getById(stationInDb.getLineID());
            logdetail.append(String.format("地铁线路：%s→%s<br/>", oldLine != null ? oldLine.getLineName() : "无", newLine != null ? newLine.getLineName() : "无"));
        }
        if (!ObjectUtils.comapreInteger(request.getModel().getDistrictID(), stationInDb.getDistrictID())) {
            DistrictPo olddistrict = districtDao.getById(stationInDb.getDistrictID());
            DistrictPo newdistrict = districtDao.getById(request.getModel().getDistrictID());
            logdetail.append(String.format("行政区：%s→%s<br/>", olddistrict != null ? olddistrict.getDistrictName() : "无", newdistrict != null ? newdistrict.getDistrictName() : "无"));
        }
        if (!ObjectUtils.comapreInteger(request.getModel().getGscopeID(), stationInDb.getGscopeID())) {
            GscopePo newgscope = gscopeDao.getById(request.getModel().getGscopeID());
            GscopePo oldgscope = gscopeDao.getById(stationInDb.getGscopeID());
            logdetail.append(String.format("板块：%s→%s<br/>", oldgscope != null ? oldgscope.getGscopeName() : "无", newgscope != null ? newgscope.getGscopeName() : "无"));

        }

        if (StringUtils.isNotBlank(logdetail.toString())) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Station, OpertionTypeEnum.Change, String.format("地铁站点%s信息变更：<br/>%s", stationInDb.getStationName(), logdetail.toString()));
        }

        return integer;
    }

    /**
     * 地铁站搜索
     */
    public PageInfo<StationPo> searchStation(SearchStationRequest request) {
        StationCriteria stationCriteria = new StationCriteria();
        BeanUtils.copyProperties(request,stationCriteria);
        if(stationCriteria.getCityId()==null || stationCriteria.getCityId()==0) {
            stationCriteria.setCityId(serviceAppConfig.cityId);
        }
        return stationDao.searchStation(stationCriteria);
    }

    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    public Integer batchDeleteStation(BatchDeleteStationRequest request) {
        List<StationPo> stations = stationDao.getByIds(request.getStationIdList());
        Integer integer = stationDao.batchDeleteStation(request);
        List<String> stationNameList = stations.stream().map(StationPo::getStationName).collect(Collectors.toList());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Station, OpertionTypeEnum.Delete,"删除地铁站点:" + CollectionUtil.join(stationNameList,","));
        return integer;
    }

    /**
     * 检查地铁站名字是否存在
     */
    public Boolean checkStationName(CheckStationNameRequest request) {
        return stationDao.checkStationNameRequest(request);
    }
}

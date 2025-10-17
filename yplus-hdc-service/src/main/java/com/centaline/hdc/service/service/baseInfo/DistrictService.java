package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.district.*;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.DistrictDao;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.entity.po.criteria.DistrictCriteria;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 行政区Service
 * */
@Service
public class DistrictService {
    @Autowired
    private DistrictDao districtDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    /**
     * 根据行政区ID查找行政区
     */
    public DistrictPo getDistrictById(GetDistrictByIdRequest request) {
        if (request.getDistrictId() <= 0)
        {
            throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
        }
        return districtDao.getById(request.getDistrictId());
    }

    /**
     * 添加行政区
     */
    public Integer addDistrict(AddDistrictRequest request) {
        CheckDistrictNameRequest checkDistrictNameRequest = new CheckDistrictNameRequest();
        checkDistrictNameRequest.setDistrictId(request.getModel().getDistrictID());
        checkDistrictNameRequest.setDistrictName(request.getModel().getDistrictName());
        checkDistrictNameRequest.setCityId(request.getModel().getCityID());
        Boolean checkName = districtDao.checkDistrictNameRequest(checkDistrictNameRequest);
        if (!checkName){
            throw new RuntimeException(ResultCode.DistrictExists.getCode().toString());
        }
        DistrictPo insert = districtDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.District, OpertionTypeEnum.Add, String.format("新增行政区: %s",insert.getDistrictName()));
        return insert.getDistrictID();
    }

    /**
     * 根据ID更新行政区信息
     */
    public Integer updateDistrict(UpdateDistrictRequest request) {
        CheckDistrictNameRequest checkDistrictNameRequest = new CheckDistrictNameRequest();
        checkDistrictNameRequest.setDistrictId(request.getModel().getDistrictID());
        checkDistrictNameRequest.setDistrictName(request.getModel().getDistrictName());
        checkDistrictNameRequest.setCityId(request.getModel().getCityID());
        Boolean checkName = districtDao.checkDistrictNameRequest(checkDistrictNameRequest);
        if (!checkName) {
            throw new RuntimeException(ResultCode.DistrictExists.getCode().toString());
        }

        DistrictPo districtInDb = districtDao.getById(request.getModel().getDistrictID());
        if (districtInDb == null) {
            throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
        }
        if (districtInDb.getUpdateTime() != null && districtInDb.getUpdateTime().getTime() > request.getModel().getUpdateTime().getTime()) {
            throw new RuntimeException(ResultCode.DistrictOutofDate.getCode().toString());
        }
        Integer result = districtDao.updateById(request.getModel());
        if (!request.getModel().getDistrictName().equals(districtInDb.getDistrictName())) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.District, OpertionTypeEnum.Change, String.format("行政区名称：%s→%s", districtInDb.getDistrictName(), request.getModel().getDistrictName()));
        }
        return result;
    }

    /**
     * 行政区搜索
     */
    public PageInfo<DistrictPo> searchDistrict(SearchDistrictRequest request) {
        DistrictCriteria districtCriteria = new DistrictCriteria();
        BeanUtils.copyProperties(request,districtCriteria);
        if(districtCriteria.getCityID()==null || districtCriteria.getCityID()==0) {
            districtCriteria.setCityID(serviceAppConfig.cityId);
        }
        return districtDao.searchDistrict(districtCriteria);
    }
    /**
     * 获取所有行政去
     */
    public List<DistrictPo> getAllDistrict(GetAllDistrictRequest request) {
        DistrictCriteria districtCriteria = new DistrictCriteria();
        BeanUtils.copyProperties(request,districtCriteria);
        return districtDao.getAllDistrict(districtCriteria);
    }

    /**
     * 根据行政区ID删除行政区
     */
    public Integer deleteDistrictById(DeleteDistrictByIdRequest request) {
        if (request.getDistrictId() == null || request.getDistrictId() <= 0) {
            throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
        }
        List<String> list = districtDao.checkDelete(request);
        if(list != null && list.size() > 0){
            throw new RuntimeException(ResultCode.DistrictNotDelete.getCode().toString());
        }
        Integer integer = districtDao.deleteDistrict(request);
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.District, OpertionTypeEnum.Delete, "删除行政区:"+request.getDistrictId());
        return integer;
    }

    /**
     * 检查行政区名字是否存在
     */
    public Boolean checkDistrictName(CheckDistrictNameRequest request) {
        return districtDao.checkDistrictNameRequest(request);
    }
}
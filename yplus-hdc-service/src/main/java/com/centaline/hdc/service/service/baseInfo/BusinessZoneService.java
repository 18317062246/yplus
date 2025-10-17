package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.businessZone.*;
import com.centaline.hdc.entity.dto.request.gscope.GetGscopeByLatLongRequest;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.BusinessZoneDao;
import com.centaline.hdc.service.dao.baseInfo.StreetDao;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import com.centaline.hdc.entity.po.criteria.BusinessZoneCriteria;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * 住宅片区Service
 * */
@Service
public class BusinessZoneService {
    @Autowired
    private BusinessZoneDao businessZoneDao;
    @Autowired
    private StreetDao streetDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private GeometryService geometryService;

    @Autowired
    private ServiceAppConfig serviceAppConfig;
    /**
     * 添加住宅片区
     */
    public Integer addBusinessZone(AddBusinessZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = businessZoneDao.getByCityAndBusinessZone(request.getModel().getCityID(), request.getModel().getZoneID(), request.getModel().getZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.BusinessZoneExists.getCode().toString());
        }
        BusinessZonePo result = businessZoneDao.insert(request.getModel());

        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Zone, OpertionTypeEnum.Add, String.format("新增住宅片区：%s", request.getModel().getZoneName()));

        return result.zoneID;
    }

    /**
     * 更新住宅片区
     */
    public Integer updateBusinessZone(UpdateBusinessZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BusinessZonePo businessZoneInDb = businessZoneDao.getById(request.getModel().getZoneID());
        if (businessZoneInDb == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        if (businessZoneInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.BusinessZoneOutofDate.getCode().toString());
        }

        Integer checkName = businessZoneDao.getByCityAndBusinessZone(request.getModel().getCityID(), request.getModel().getZoneID(), request.getModel().getZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.BusinessZoneExists.getCode().toString());
        }
        Integer result = businessZoneDao.updateById(request.getModel());
        BusinessZonePo businessZone = businessZoneDao.getById(request.getModel().getZoneID());

        StringBuilder operationLogContent = new StringBuilder();
        if (!Objects.equals(businessZone.getZoneName(), businessZoneInDb.getZoneName())) {
            operationLogContent.append("住宅片区:" + businessZoneInDb.getZoneName() + "→" + businessZone.getZoneName()+"<br/>");
        }
        if (!Objects.equals(businessZone.getBusinessDistrictID(), businessZoneInDb.getBusinessDistrictID())) {
            // 单独修改战区时加上片区名称
            if(StringUtils.isBlank(operationLogContent.toString())){
                operationLogContent.append("住宅片区:" + businessZoneInDb.getZoneName() +"<br/>");
            }
            operationLogContent.append("住宅战区:" + businessZoneInDb.getBusinessDistrictName() + "→" + businessZone.getBusinessDistrictName() );
        }
        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Zone, OpertionTypeEnum.Change, operationLogContent.toString());
        }
        return result;
    }


    /**
     * 搜索住宅片区
     */
    public PageInfo<BusinessZonePo> searchBusinessZone(SearchBusinessZoneRequest request) {
        BusinessZoneCriteria criteria = new BusinessZoneCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return businessZoneDao.searchByCriteria(criteria);
    }

    /**
     * 根据城市id和片区id查询住宅片区信息
     */
    public BusinessZonePo getBusinessZoneById(GetBusinessZoneByIdRequest request) {
        BusinessZonePo businessZone = businessZoneDao.getById(request.getZoneId());
        if (businessZone == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        return businessZone;
    }


    /**
     * 根据住宅片区id删除住宅片区信息
     */
    public Integer deleteBusinessZone(DeleteBusinessZoneRequest request) {
        BusinessZonePo businessZone = businessZoneDao.getById(request.getZoneId());
        if (businessZone == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }

        List<String> checkDeleteList = businessZoneDao.checkDelete(businessZone.getZoneID());

        if (checkDeleteList != null && checkDeleteList.size() > 0) {
            String msg = StringUtils.join(checkDeleteList, "、");
            Throwable throwable = new Throwable(ResultCode.BusinessZoneNotDelete.getMessage().replace("{0}",msg));
            throw new RuntimeException(ResultCode.BusinessZoneNotDelete.getCode().toString(),throwable);
        }
        Integer result = businessZoneDao.markForDelete(request.getZoneId());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Zone, OpertionTypeEnum.Delete, String.format("删除住宅片区：%s", businessZone.getZoneName()));

        return result;
    }

    /**
     * 检查住宅片区名字是否存在
     */
    public Boolean checkBusinessZoneName(CheckBusinessZoneNameRequest request) {
        Integer count = businessZoneDao.getByCityAndBusinessZone(request.getCityId(), request.getZoneId(), request.getZoneName());
        return count > 0;
    }
    /**
     * 通过坐标获取所属板块/行政区
     */
    public BusinessZonePo getBusinessZoneByLatLong(GetBusinessZoneByLatLongRequest request) {
        if (request.latitudes == null ||
                request.longitudes == null
        ) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return geometryService.getBusinessZoneByLatLong(request.getLongitudes(), request.getLatitudes());
    }

}
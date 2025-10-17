package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.officeZone.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.OfficeZonePo;
import com.centaline.hdc.entity.po.criteria.OfficeZoneCriteria;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.OfficeZoneDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 写字楼片区Service
 * */
@Service
public class OfficeZoneService {
    
    @Autowired
    private OfficeZoneDao officeZoneDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    
    /**
     * 添加写字楼片区
     */
    public Integer addOfficeZone(AddOrUpdateOfficeZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getOfficeZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = officeZoneDao.getByCityAndOfficeZone(request.getModel().getCityID(), request.getModel().getOfficeZoneID(), request.getModel().getOfficeZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.OfficeZoneExists.getCode().toString());
        }

        OfficeZonePo result = officeZoneDao.insert(request.getModel());

        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.OfficeZone, OpertionTypeEnum.Add, String.format("新增写字楼片区：%s", request.getModel().getOfficeZoneName()));

        return result.officeZoneID;
    }

    /**
     * 更新写字楼片区
     */
    public Integer updateOfficeZone(AddOrUpdateOfficeZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getOfficeZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        OfficeZonePo officeZoneInDb = officeZoneDao.getById(request.getModel().getOfficeZoneID());
        if (officeZoneInDb == null) {
            throw new RuntimeException(ResultCode.OfficeZoneNotFound.getCode().toString());
        }
        if (officeZoneInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.OfficeZoneOutOfDate.getCode().toString());
        }

        Integer checkName = officeZoneDao.getByCityAndOfficeZone(request.getModel().getCityID(), request.getModel().getOfficeZoneID(), request.getModel().getOfficeZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.OfficeZoneExists.getCode().toString());
        }

        Integer result = officeZoneDao.updateById(request.getModel());
        OfficeZonePo officeZone = officeZoneDao.getById(request.getModel().getOfficeZoneID());

        StringBuilder operationLogContent = new StringBuilder();
        if (!Objects.equals(officeZone.getOfficeZoneName(), officeZoneInDb.getOfficeZoneName())) {
            operationLogContent.append("写字楼片区名称：" + officeZoneInDb.getOfficeZoneName() + "→" + officeZone.getOfficeZoneName()+ "<br/>");
        }
        if (!officeZone.getOfficeDistrictID().equals(officeZoneInDb.getOfficeDistrictID())) {
            // 单独修改战区时加上片区名称
            if(StringUtils.isBlank(operationLogContent.toString())){
                operationLogContent.append("写字楼片区:" + officeZoneInDb.getOfficeDistrictName() +"<br/>");
            }
            operationLogContent.append("写字楼战区：" + officeZoneInDb.getOfficeDistrictName() + "→" + officeZone.getOfficeDistrictName() );
        }
        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.OfficeZone, OpertionTypeEnum.Change, operationLogContent.toString());
        }
        return result;
    }


    /**
     * 搜索写字楼片区
     */
    public List<OfficeZonePo> searchOfficeZone(SearchOfficeZoneRequest request) {
        OfficeZoneCriteria criteria = new OfficeZoneCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return officeZoneDao.searchByCriteria(criteria);
    }

    public PageInfo<OfficeZonePo> searchOfficeZonePage(SearchOfficeZoneRequest request) {
        OfficeZoneCriteria criteria = new OfficeZoneCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return officeZoneDao.searchPageByCriteria(criteria);
    }

    /**
     * 根据城市id和片区id查询写字楼片区信息
     */
    public OfficeZonePo getOfficeZoneById(GetOfficeZoneByIdRequest request) {
        OfficeZonePo officeZone = officeZoneDao.getById(request.getOfficeZoneId());
        if (officeZone == null) {
            throw new RuntimeException(ResultCode.OfficeZoneNotFound.getCode().toString());
        }
        return officeZone;
    }


    /**
     * 根据写字楼片区id删除写字楼片区信息
     */
    public Integer deleteOfficeZone(DeleteOfficeZoneRequest request) {
        OfficeZonePo officeZone = officeZoneDao.getById(request.getOfficeZoneID());
        if (officeZone == null) {
            throw new RuntimeException(ResultCode.OfficeZoneNotFound.getCode().toString());
        }
        List<String> checkDeleteList = officeZoneDao.checkDelete(officeZone.getOfficeZoneID());
        if (checkDeleteList != null && checkDeleteList.size() > 0) {
            String msg = StringUtils.join(checkDeleteList, "、");
            Throwable throwable = new Throwable(ResultCode.OfficeZoneNotDelete.getMessage().replace("{0}",msg));
            throw new RuntimeException(ResultCode.OfficeZoneNotDelete.getCode().toString(), throwable);
        }
        Integer result = officeZoneDao.markForDelete(request.getOfficeZoneID());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.OfficeZone, OpertionTypeEnum.Delete, String.format("删除写字楼片区：%s", officeZone.getOfficeZoneName()));

        return result;
    }

    /**
     * 检查写字楼片区名字是否存在
     */
    public Boolean checkOfficeZoneName(CheckOfficeZoneNameRequest request) {
        Integer count = officeZoneDao.getByCityAndOfficeZone(request.getCityId(), request.getOfficeZoneId(), request.getOfficeZoneName());
        return count > 0;
    }
}
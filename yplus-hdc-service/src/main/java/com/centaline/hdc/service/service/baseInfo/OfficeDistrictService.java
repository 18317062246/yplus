package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.officeDistrict.*;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.OfficeDistrictDao;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.OfficeDistrictPo;
import com.centaline.hdc.entity.po.criteria.OfficeDistrictCriteria;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 写字楼战区Service
 * */
@Service
public class OfficeDistrictService {

    @Autowired
    private OfficeDistrictDao officeDistrictDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;

    /**
     * 添加写字楼战区
     */
    public Boolean addOfficeDistrict(AddOrUpdateOfficeDistrictRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getOfficeDistrictName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = officeDistrictDao.checkName(request.getModel().getOfficeDistrictName(), null);
        if (checkName!=null && checkName > 0) {
            throw new RuntimeException(ResultCode.OfficeDistrictExists.getCode().toString());
        }
        OfficeDistrictPo result = null;
        try {
            result = officeDistrictDao.insert(request.getModel());
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.OfficeDistrict,
                    OpertionTypeEnum.Add, String.format("新增写字楼战区：%s", request.getModel().getOfficeDistrictName()));
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return result == null ? false : result.getOfficeDistrictID() > 0;
    }

    /**
     * 更新写字楼战区
     */
    public Boolean updateOfficeDistrict(AddOrUpdateOfficeDistrictRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getOfficeDistrictName())
                || request.getModel().getUpdateTime()==null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        OfficeDistrictPo officeDistrictInDb = officeDistrictDao.getById(request.getModel().getOfficeDistrictID());
        if (officeDistrictInDb == null) {
            throw new RuntimeException(ResultCode.OfficeDistrictNotFound.getCode().toString());
        }
        if (officeDistrictInDb.getUpdateTime()!=null && officeDistrictInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.OfficeDistrictOutOfDate.getCode().toString());
        }

        Integer checkName = officeDistrictDao.checkName(request.getModel().getOfficeDistrictName(), request.getModel().getOfficeDistrictID());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.OfficeDistrictExists.getCode().toString());
        }

        Integer result = 0;
        try {
            result = officeDistrictDao.updateById(request.getModel());
        } catch (Exception ex) {
            Throwable throwable = new Throwable("更新写字楼战区失败");
            throw new RuntimeException(throwable);
        }
        OfficeDistrictPo officeDistrictPo = officeDistrictDao.getById(request.getModel().getOfficeDistrictID());

        StringBuilder operationLogContent = new StringBuilder();
        if (!Objects.equals(officeDistrictPo.getOfficeDistrictName(), officeDistrictInDb.getOfficeDistrictName())) {
            operationLogContent.append("写字楼战区名称:" + officeDistrictInDb.getOfficeDistrictName() + "->" + officeDistrictPo.getOfficeDistrictName());
        }
        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.OfficeDistrict, OpertionTypeEnum.Change,
                    operationLogContent.toString());
        }
        return result>0;
    }


    /**
     * 搜索写字楼战区
     */
    public List<OfficeDistrictPo> searchOfficeDistrict(GetAllOfficeDistrictRequest request) {
        OfficeDistrictCriteria criteria = new OfficeDistrictCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return officeDistrictDao.searchByCriteria(criteria);
    }

    /**
     * 搜索片区
     */
    public PageInfo<OfficeDistrictPo> searchByCriteriaForPage(SearchOfficeDistrictRequest request) {
        OfficeDistrictCriteria criteria = new OfficeDistrictCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        PageHelper.startPage(criteria.getPageIndex(), criteria.getPageSize());
        List<OfficeDistrictPo> resultList = officeDistrictDao.searchByCriteria(criteria);
        PageInfo<OfficeDistrictPo> pageResult = new PageInfo<OfficeDistrictPo>(resultList);
        return pageResult;
    }
    /**
     * 获取写字楼战区
     */
    public OfficeDistrictPo getOfficeDistrictById(GetOfficeDistrictByIdRequest request) {
        return officeDistrictDao.getById(request.getOfficeDistrictId());
    }


    /**
     * 根据地理id删除写字楼战区
     */
    public Boolean deleteOfficeDistrict(DeleteOfficeDistrictRequest request) {
        OfficeDistrictPo officeDistrict = officeDistrictDao.getById(request.getOfficeDistrictId());
        if (officeDistrict == null) {
            throw new RuntimeException(ResultCode.OfficeDistrictNotFound.getCode().toString());
        }
        Integer checkDeleteList = officeDistrictDao.checkDelete(officeDistrict.getOfficeDistrictID());
        if (checkDeleteList != null && checkDeleteList > 0) {
            throw new RuntimeException(ResultCode.OfficeDistrictNotDelete.getCode().toString());
        }
        Integer result = officeDistrictDao.markForDelete(request.getOfficeDistrictId());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.OfficeDistrict,
                OpertionTypeEnum.Delete, String.format("删除写字楼战区：%s", officeDistrict.getOfficeDistrictName()));

        return result>0;
    }

    /**
     * 检查写字楼战区名字是否存在
     */
    public Boolean checkOfficeDistrictName(CheckOfficeDistrictNameRequest request) {
        Integer count = officeDistrictDao.checkName(request.getOfficeDistrictName(), null);
        return count > 0;
    }
}
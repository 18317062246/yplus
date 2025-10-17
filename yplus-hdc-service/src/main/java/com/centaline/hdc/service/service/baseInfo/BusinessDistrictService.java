package com.centaline.hdc.service.service.baseInfo;

import cn.hutool.core.collection.CollectionUtil;
import com.centaline.hdc.entity.dto.request.businessDistrict.*;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.BusinessDistrictDao;
import com.centaline.hdc.service.dao.baseInfo.EnumItemDao;
import com.centaline.hdc.service.utils.CompareUtils.CompareUtils;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.centaline.hdc.entity.po.criteria.BusinessDistrictCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 住宅战区Service
 * */
@Service
public class BusinessDistrictService {
    @Autowired
    private BusinessDistrictDao businessDistrictDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    @Autowired
    private EnumItemDao enumItemDao;

    /**
     * 添加住宅战区
     */
    public Boolean addBusinessDistrict(AddBusinessDistrictRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getBusinessDistrictName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = businessDistrictDao.checkName(request.getModel().getBusinessDistrictName(), null);
        if (checkName!=null && checkName > 0) {
            throw new RuntimeException(ResultCode.BusinessDistrictExists.getCode().toString());
        }
        BusinessDistrictPo result = null;
        try {
            result = businessDistrictDao.insert(request.getModel());
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.BusinessDistrict,
                    OpertionTypeEnum.Add, String.format("新增住宅战区：%s", request.getModel().getBusinessDistrictName()));


        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return result == null ? false : result.getBusinessDistrictID() > 0;
    }

    /**
     * 更新住宅战区
     */
    public Boolean updateBusinessDistrict(UpdateBusinessDistrictRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getBusinessDistrictName())
                || request.getModel().getUpdateTime()==null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BusinessDistrictPo businessDistrictInDb = businessDistrictDao.getById(request.getModel().getBusinessDistrictID());
        if (businessDistrictInDb == null) {
            throw new RuntimeException(ResultCode.BusinessDistrictNotFound.getCode().toString());
        }
        if (businessDistrictInDb.getUpdateTime()!=null && businessDistrictInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.BusinessDistrictOutofDate.getCode().toString());
        }

        Integer checkName = businessDistrictDao.checkName(request.getModel().getBusinessDistrictName(), request.getModel().getBusinessDistrictID());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.BusinessDistrictExists.getCode().toString());
        }

        Integer result = 0;
        try {
            result = businessDistrictDao.updateById(request.getModel());
        } catch (Exception ex) {
            Throwable throwable = new Throwable("更新住宅战区失败");
            throw new RuntimeException(throwable);
        }
        BusinessDistrictPo businessDistrictPo = businessDistrictDao.getById(request.getModel().getBusinessDistrictID());

        StringBuilder operationLogContent = new StringBuilder();
        if (!Objects.equals(businessDistrictPo.getBusinessDistrictName(), businessDistrictInDb.getBusinessDistrictName())) {
            operationLogContent.append("住宅战区名称更新:" + businessDistrictInDb.getBusinessDistrictName() + "→" + businessDistrictPo.getBusinessDistrictName());
        }
        // 房源类型日志
        List<Integer> newDistrictTypes = businessDistrictPo.getDistrictTypes();
        List<Integer> oldDistrictTypes = businessDistrictInDb.getDistrictTypes();
        if(!new CompareUtils<List>().compareListInteger(newDistrictTypes,oldDistrictTypes)){
            List<String> itemNameList = new ArrayList<>();
            itemNameList.add(HDCEnumConstants.DISTRICT_TYPE);
            Map<String,String> itemMap = new HashMap<>();
            if(StringUtils.isBlank(operationLogContent.toString())){
                operationLogContent.append("住宅战区:" + businessDistrictInDb.getBusinessDistrictName());
            }
            if(CollectionUtil.isNotEmpty(itemNameList)){
                itemMap = enumItemDao.batchGetByName(itemNameList);
                List<String> oldDistrictTypeNames = new ArrayList<>();
                List<String> newDistrictTypeNames = new ArrayList<>();
                if(CollectionUtil.isNotEmpty(oldDistrictTypes)){
                    for (Integer oldDistrictType : oldDistrictTypes) {
                        oldDistrictTypeNames.add(itemMap.get(HDCEnumConstants.DISTRICT_TYPE+oldDistrictType)) ;
                    }

                }
                if(CollectionUtil.isNotEmpty(newDistrictTypes)){
                    for (Integer newDistrictType : newDistrictTypes) {
                        newDistrictTypeNames.add(itemMap.get(HDCEnumConstants.DISTRICT_TYPE+newDistrictType)) ;
                    }
                }
                operationLogContent.append("房源类型:" +  CollectionUtil.join(oldDistrictTypeNames,"，")  + "→" + CollectionUtil.join(newDistrictTypeNames,"，") );
            }else {
                operationLogContent.append("房源类型ID:" +  CollectionUtil.join(oldDistrictTypes,"，")  + "→" + CollectionUtil.join(newDistrictTypes,"，") );
            }
        }


        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.BusinessDistrict, OpertionTypeEnum.Change,
                    operationLogContent.toString());
        }
        return result>0;
    }


    /**
     * 搜索住宅战区
     */
    public List<BusinessDistrictPo> searchBusinessDistrict(GetAllBusinessDistrictRequest request) {
        BusinessDistrictCriteria criteria = new BusinessDistrictCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return businessDistrictDao.searchByCriteria(criteria);
    }

    public PageInfo<BusinessDistrictPo> searchBusinessDistrict(SearchBusinessDistrictRequest request) {
        BusinessDistrictCriteria criteria = new BusinessDistrictCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return businessDistrictDao.searchByCriteriaForPage(criteria);
    }


    /**
     * 获取住宅战区
     */
    public BusinessDistrictPo getBusinessDistrictById(GetBusinessDistrictByIdRequest request) {

        return businessDistrictDao.getById(request.getBusinessDistrictId());
    }


    /**
     * 根据地理id删除住宅战区
     */
    public Boolean deleteBusinessDistrict(DeleteBusinessDistrictRequest request) {
        BusinessDistrictPo businessDistrict = businessDistrictDao.getById(request.getBusinessDistrictId());
        if (businessDistrict == null) {
            throw new RuntimeException(ResultCode.BusinessDistrictNotFound.getCode().toString());
        }
        Integer checkDeleteList = businessDistrictDao.checkDelete(businessDistrict.getBusinessDistrictID());
        if (checkDeleteList != null && checkDeleteList > 0) {
            throw new RuntimeException(ResultCode.BusinessDistrictNotDelete.getCode().toString());
        }
        Integer result = businessDistrictDao.markForDelete(request.getBusinessDistrictId());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.BusinessDistrict,
                OpertionTypeEnum.Delete, String.format("删除住宅战区：%s", businessDistrict.getBusinessDistrictName()));

        return result>0;
    }

    /**
     * 检查住宅战区名字是否存在
     */
    public Boolean checkBusinessDistrictName(CheckBusinessDistrictNameRequest request) {
        Integer count = businessDistrictDao.checkName(request.getBusinessDistrictName(), null);
        return count > 0;
    }

    public List<EnumItemPo> selectDistrictTypes(GetBusinessDistrictByIdRequest request) {
        return businessDistrictDao.selectDistrictTypes(request.getBusinessDistrictId());
    }

}
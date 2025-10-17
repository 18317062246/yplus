package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.shopDistrict.*;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.ShopDistrictDao;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.ShopDistrictPo;
import com.centaline.hdc.entity.po.criteria.ShopDistrictCriteria;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 工商铺战区Service
 * */
@Service
public class ShopDistrictService {
    @Autowired
    private ShopDistrictDao shopDistrictDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;

    /**
     * 添加工商铺战区
     */
    public Boolean addShopDistrict(AddOrUpdateShopDistrictRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getShopDistrictName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = shopDistrictDao.checkName(request.getModel().getShopDistrictName(), null);
        if (checkName!=null && checkName > 0) {
            throw new RuntimeException(ResultCode.ShopDistrictExists.getCode().toString());
        }
        ShopDistrictPo result = null;
        try {
            result = shopDistrictDao.insert(request.getModel());
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.ShopDistrict,
                    OpertionTypeEnum.Add, String.format("新增商铺战区：%s", request.getModel().getShopDistrictName()));


        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return result == null ? false : result.getShopDistrictID() > 0;
    }

    /**
     * 更新工商铺战区
     */
    public Boolean updateShopDistrict(AddOrUpdateShopDistrictRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getShopDistrictName())
                || request.getModel().getUpdateTime()==null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        ShopDistrictPo shopDistrictInDb = shopDistrictDao.getById(request.getModel().getShopDistrictID());
        if (shopDistrictInDb == null) {
            throw new RuntimeException(ResultCode.ShopDistrictNotFound.getCode().toString());
        }
        if (shopDistrictInDb.getUpdateTime()!=null && shopDistrictInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.ShopDistrictOutOfDate.getCode().toString());
        }

        Integer checkName = shopDistrictDao.checkName(request.getModel().getShopDistrictName(), request.getModel().getShopDistrictID());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.ShopDistrictExists.getCode().toString());
        }

        Integer result = 0;
        try {
            result = shopDistrictDao.updateById(request.getModel());
        } catch (Exception ex) {
            Throwable throwable = new Throwable("更新商铺战区失败");
            throw new RuntimeException(throwable);
        }
        ShopDistrictPo shopDistrictPo = shopDistrictDao.getById(request.getModel().getShopDistrictID());

        StringBuilder operationLogContent = new StringBuilder();
        if (!Objects.equals(shopDistrictPo.getShopDistrictName(), shopDistrictInDb.getShopDistrictName())) {
            operationLogContent.append("商铺战区名称:" + shopDistrictInDb.getShopDistrictName() + "->" + shopDistrictPo.getShopDistrictName());
        }
        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.ShopDistrict, OpertionTypeEnum.Change,
                    operationLogContent.toString());
        }
        return result>0;
    }


    public List<ShopDistrictPo> getAllShopDistrict(GetAllShopDistrictRequest request) {
        ShopDistrictCriteria criteria = new ShopDistrictCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return shopDistrictDao.searchByCriteria(criteria);
    }

    public PageInfo<ShopDistrictPo> searchShopDistrict(SearchShopDistrictRequest request) {
        ShopDistrictCriteria criteria = new ShopDistrictCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return shopDistrictDao.searchByCriteriaForPage(criteria);
    }


    /**
     * 获取工商铺战区
     */
    public ShopDistrictPo getShopDistrictById(GetShopDistrictByIdRequest request) {
        return shopDistrictDao.getById(request.getShopDistrictId());
    }

    /**
     * 根据地理id删除工商铺战区
     */
    public Boolean deleteShopDistrict(DeleteShopDistrictRequest request) {
        ShopDistrictPo shopDistrict = shopDistrictDao.getById(request.getShopDistrictId());
        if (shopDistrict == null) {
            throw new RuntimeException(ResultCode.ShopDistrictNotFound.getCode().toString());
        }
        Integer checkDeleteList = shopDistrictDao.checkDelete(shopDistrict.getShopDistrictID());
        if (checkDeleteList != null && checkDeleteList > 0) {
            throw new RuntimeException(ResultCode.ShopDistrictNotDelete.getCode().toString());
        }
        Integer result = shopDistrictDao.markForDelete(request.getShopDistrictId());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.ShopDistrict,
                OpertionTypeEnum.Delete, String.format("删除商铺战区：%s", shopDistrict.getShopDistrictName()));

        return result>0;
    }

    /**
     * 检查工商铺战区名字是否存在
     */
    public Boolean checkShopDistrictName(CheckShopDistrictNameRequest request) {
        Integer count = shopDistrictDao.checkName(request.getShopDistrictName(), null);
        return count > 0;
    }
}
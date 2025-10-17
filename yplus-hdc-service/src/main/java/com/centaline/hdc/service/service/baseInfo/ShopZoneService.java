package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.shopZone.*;
import com.centaline.hdc.service.dao.baseInfo.ShopZoneDao;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;
import com.centaline.hdc.entity.po.criteria.ShopZoneCriteria;
import com.centaline.hdc.service.config.ServiceAppConfig;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 工商铺片区Service
 * */
@Service
public class ShopZoneService {
    @Autowired
    private ShopZoneDao shopZoneDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    /**
     * 添加工商铺片区
     */
    public Integer addShopZone(AddOrUpdateShopZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getShopZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = shopZoneDao.getByCityAndShopZone(request.getModel().getCityID(), request.getModel().getShopZoneID(), request.getModel().getShopZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.ShopZoneExists.getCode().toString());
        }

        ShopZonePo result = shopZoneDao.insert(request.getModel());

        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.ShopZone, OpertionTypeEnum.Add, String.format("新增商铺片区：%s", request.getModel().getShopZoneName()));

        return result.shopZoneID;
    }

    /**
     * 更新工商铺片区
     */
    public Integer updateShopZone(AddOrUpdateShopZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getShopZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        ShopZonePo shopZoneInDb = shopZoneDao.getById(request.getModel().getShopZoneID());
        if (shopZoneInDb == null) {
            throw new RuntimeException(ResultCode.ShopZoneNotFound.getCode().toString());
        }
        if (shopZoneInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.ShopZoneOutOfDate.getCode().toString());
        }

        Integer checkName = shopZoneDao.getByCityAndShopZone(request.getModel().getCityID(), request.getModel().getShopZoneID(), request.getModel().getShopZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.ShopZoneExists.getCode().toString());
        }

        Integer result = shopZoneDao.updateById(request.getModel());
        ShopZonePo shopZone = shopZoneDao.getById(request.getModel().getShopZoneID());

        StringBuilder operationLogContent = new StringBuilder();
        if (!Objects.equals(shopZone.getShopZoneName(), shopZoneInDb.getShopZoneName())) {
            operationLogContent.append("商铺片区名称：" + shopZoneInDb.getShopZoneName() + "→" + shopZone.getShopZoneName()+ "<br/>");
        }
        if (!shopZone.getShopDistrictID().equals(shopZoneInDb.getShopDistrictID())) {
            // 单独修改战区时加上片区名称
            if(StringUtils.isBlank(operationLogContent.toString())){
                operationLogContent.append("商铺片区:" + shopZoneInDb.getShopDistrictName() +"<br/>");
            }
            operationLogContent.append("商铺战区：" + shopZoneInDb.getShopDistrictName() + "→" + shopZone.getShopDistrictName() );
        }
        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.ShopZone, OpertionTypeEnum.Change, operationLogContent.toString());
        }
        return result;
    }


    /**
     * 根据城市id和片区id查询工商铺片区信息
     */
    public ShopZonePo getShopZoneById(GetShopZoneByIdRequest request) {
        ShopZonePo shopZone = shopZoneDao.getById(request.getShopZoneId());
        if (shopZone == null) {
            throw new RuntimeException(ResultCode.ShopZoneNotFound.getCode().toString());
        }
        return shopZone;
    }

    /**
     * 搜索工商铺片区
     */
    public List<ShopZonePo> searchShopZone(SearchShopZoneRequest request) {
        ShopZoneCriteria criteria = new ShopZoneCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return shopZoneDao.searchByCriteria(criteria);
    }

    public PageInfo<ShopZonePo> searchShopZonePage(SearchShopZoneRequest request) {
        ShopZoneCriteria criteria = new ShopZoneCriteria();
        BeanUtils.copyProperties(request, criteria);
        if(criteria.getCityID()==null || criteria.getCityID()==0) {
            criteria.setCityID(serviceAppConfig.cityId);
        }
        return shopZoneDao.searchPageByCriteria(criteria);
    }


    /**
     * 根据工商铺片区id删除工商铺片区信息
     */
    public Integer deleteShopZone(DeleteShopZoneRequest request) {
        ShopZonePo shopZone = shopZoneDao.getById(request.getShopZoneId());
        if (shopZone == null) {
            throw new RuntimeException(ResultCode.ShopZoneNotFound.getCode().toString());
        }
        List<String> checkDeleteList = shopZoneDao.checkDelete(shopZone.getShopZoneID());
        if (checkDeleteList != null && checkDeleteList.size() > 0) {
            String msg = StringUtils.join(checkDeleteList, "、");
            Throwable throwable = new Throwable(ResultCode.ShopZoneNotDelete.getMessage().replace("{0}", msg));
            throw new RuntimeException(ResultCode.ShopZoneNotDelete.getCode().toString(), throwable);
        }
        Integer result = shopZoneDao.markForDelete(request.getShopZoneId());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.ShopZone, OpertionTypeEnum.Delete, String.format("删除商铺片区：%s", shopZone.getShopZoneName()));
        return result;
    }

    /**
     * 检查工商铺片区名字是否存在
     */
    public Boolean checkShopZoneName(CheckShopZoneNameRequest request) {
        Integer count = shopZoneDao.getByCityAndShopZone(request.getCityId(), request.getShopZoneId(), request.getShopZoneName());
        return count > 0;
    }
}
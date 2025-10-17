package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.request.store.CheckStoreNameRequest;
import com.centaline.hdc.entity.dto.request.store.DeleteStoreRequest;
import com.centaline.hdc.entity.po.baseInfo.StorePo;
import com.centaline.hdc.entity.po.criteria.StoreCriteria;
import com.centaline.hdc.entity.po.estate.EstateStorePo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.StoreMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/8 11:14
 */
@Component
@DS("hdc")
public class StoreDao implements IBaseDao<StorePo, Integer> {
    @Resource
    private StoreMapper storeMapper;

    /**
     * 添加门店信息
     */
    @Override
    public StorePo insert(StorePo t) {
        t.setCreateTime(new Date());
        t.setCreateTime(new Date());
        Integer insert = storeMapper.insert(t);
        t.setStoreID(insert);
        return insert > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    /**
     * 更新门店信息
     */
    @Override
    public Integer updateById(StorePo t) {
        t.setUpdateTime(new Date());
        return storeMapper.updateById(t);
    }

    /**
     * 根据id查找门店信息
     */
    @Override
    public StorePo getById(Integer integer) {
        StorePo byId = storeMapper.getById(integer);
        List<EstateStorePo> estateStorePos = storeMapper.getStoreEstateRelation(integer);
        List<Integer> estateIds = estateStorePos.stream().map(EstateStorePo::getEstateID).collect(Collectors.toList());
        byId.setEstateIds(estateIds);
        byId.setHouseList(estateStorePos);
        return byId;
    }

    /**
     * 搜索门店
     */
    public PageInfo<StorePo> searchStation(StoreCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<StorePo> resultList = storeMapper.searchStore(request);
        PageInfo<StorePo> pageResult = new PageInfo<StorePo>(resultList);
        return pageResult;
    }

    /**
     * 根据门店id列表批量删除门店
     */
    public Integer deleteStore(DeleteStoreRequest request){
        return storeMapper.deleteStore(request.getStoreId());
    }

    /**
     * 检查是否重复
     */
    public Boolean checkStoreName(CheckStoreNameRequest request){
        Integer integer = storeMapper.checkStoreName(request.getStoreId(),request.getStoreName(),request.getCityID());
        if(integer > 0){
            return false;
        }else{
            return true;
        }
    }
}

package com.centaline.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.estate.EstateUplinkInfoPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.EstateUplinkInfoMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 楼盘
 */
@Component
@DS("hdc")
public class EstateUplinkInfoDao  implements IBaseDao<EstateUplinkInfoPo, Integer> {
    @Resource
    private EstateUplinkInfoMapper estateUplinkInfoMapper;

    @Override
    public EstateUplinkInfoPo insert(EstateUplinkInfoPo t) {
        Integer result = estateUplinkInfoMapper.insert(t);
        return result > -1 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(EstateUplinkInfoPo t) {
        Integer result = estateUplinkInfoMapper.updateById(t);
        return result;
    }

    @Override
    public EstateUplinkInfoPo getById(Integer integer) {
        return null;
    }


    /**
     * 根据EstateID获取信息
     */
    public EstateUplinkInfoPo getByEstateId(Integer estateId) {
        return estateUplinkInfoMapper.getByEstateId(estateId);
    }

    /**
     * 根据EstateID获取是否存在
     */
    public Integer getCountByEstateId(Integer estateId) {
        return estateUplinkInfoMapper.getCountByEstateId(estateId);
    }

    /**
     * 初始化
     * */
    public  Integer  initUplinkInfo(Integer estateId) {
        return estateUplinkInfoMapper.initUplinkInfo(estateId);
    }
}
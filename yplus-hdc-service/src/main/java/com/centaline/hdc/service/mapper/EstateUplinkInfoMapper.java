package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.estate.EstateUplinkInfoPo;
import org.springframework.stereotype.Repository;

/**
 * 楼盘表附加工商写字楼信息
 * */
@Repository
public interface EstateUplinkInfoMapper {

     /**
      * 根据EstateID获取信息
      * */
     EstateUplinkInfoPo getByEstateId(Integer estateId);

     /**
      * 根据EstateID获取是否存在
      * */
     Integer getCountByEstateId(Integer estateId);

     /**
      * 添加
      * */
     Integer insert(EstateUplinkInfoPo po);
     /**
      * 修改
      * */
     Integer updateById(EstateUplinkInfoPo po);

     /**
     * 初始化
     * */
     Integer  initUplinkInfo(Integer estateId);
}

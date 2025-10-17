package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import com.centaline.hdc.entity.po.criteria.BusinessZoneCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
* 板块
* */
@Repository
public interface BusinessZoneMapper {
    /**
     * 根据城市id和名字查找片区总数
     */
    Integer getByCityAndBusinessZone(@Param("cityId") Integer cityId, @Param("zoneId") Integer businessZoneId, @Param("zoneName") String businessZoneName);

    /**
     * 搜索片区
     */
    List<BusinessZonePo>  searchByCriteria(BusinessZoneCriteria criteria);

    /**
     * 判断是否允许删除
     */
    List<String> checkDelete(@Param("zoneId") Integer zoneId);

    /**
     * 根据id删除 记录用户no和用户名
     */
    Integer markForDelete(@Param("id") Integer id, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 更新片区信息
     */
    Integer updateById(BusinessZonePo t);

    /**
     * 添加片区
     */
    Integer insert(BusinessZonePo t);

    /**
     * 查找单个片区
     */
    BusinessZonePo getById(Integer zoneId);
}

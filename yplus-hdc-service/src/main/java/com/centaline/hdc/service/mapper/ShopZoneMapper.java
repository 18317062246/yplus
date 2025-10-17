package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;
import com.centaline.hdc.entity.po.criteria.ShopZoneCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopZoneMapper {

    /**
     * 搜索片区
     */
    List<ShopZonePo>  searchByCriteria(ShopZoneCriteria criteria);

    /**
     * 判断是否允许删除
     */
    List<String> checkDelete(@Param("shopZoneId") Integer shopZoneId);

    /**
     * 根据id删除 记录用户no和用户名
     */
    Integer markForDelete(@Param("id") Integer id, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 更新片区信息
     */
    Integer updateById(ShopZonePo t);

    /**
     * 添加片区
     */
    Integer insert(ShopZonePo t);

    /**
     * 查找单个片区
     */
    ShopZonePo getById(Integer shopZoneId);

    /**
     * 根据城市id和名字查找片区总数
     */
    Integer getByCityAndShopZone(@Param("cityId") Integer cityId, @Param("shopZoneId") Integer shopZoneId, @Param("shopZoneName") String shopZoneName);

}

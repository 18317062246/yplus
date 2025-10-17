package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.ShopDistrictPo;
import com.centaline.hdc.entity.po.criteria.ShopDistrictCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopDistrictMapper {
    
    ShopDistrictPo getById(Integer id);

    /**
     * 搜索片区
     */
    List<ShopDistrictPo> searchByCriteria(ShopDistrictCriteria criteria);

    /**
     * 根据id删除 记录用户no和用户名
     */
    Integer markForDelete(@Param("id") Integer id, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 更新片区信息
     */
    Integer updateById(ShopDistrictPo t);

    /**
     * 添加片区
     */
    Integer insert(ShopDistrictPo t);

    /**
     * 检查能否删除
     */
    Integer checkDelete(Integer id);
    /**
     * 检查能否添加
     */
    Integer checkName(@Param("name") String name,@Param("id") Integer id);
}
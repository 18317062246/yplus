package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.centaline.hdc.entity.po.criteria.BusinessDistrictCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * 住宅战区
 * */
@Repository
public interface BusinessDistrictMapper {
    BusinessDistrictPo getById(Integer id);

    /**
     * 搜索片区
     */
    List<BusinessDistrictPo> searchByCriteria(BusinessDistrictCriteria criteria);

    /**
     * 根据id删除 记录用户no和用户名
     */
    Integer markForDelete(@Param("id") Integer id, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 更新片区信息
     */
    Integer updateById(BusinessDistrictPo t);

    /**
     * 添加片区
     */
    Integer insert(BusinessDistrictPo t);

    /**
     * 检查能否删除
     */
    Integer checkDelete(Integer id);
    /**
     * 检查能否添加
     */
    Integer checkName(@Param("name") String name,@Param("id") Integer id);

    Integer insertBatchUpdateBusinessDistrictDistrictType(@Param("businessDistrictId") int businessDistrictId, List<Integer> districtTypes);

    Integer deleteBatchUpdateBusinessDistrictDistrictType(@Param("businessDistrictId") int businessDistrictId);

    List<Integer> selectBusinessDistrictDistrictType(@Param("businessDistrictId") int businessDistrictId);

    List<EnumItemPo> selectDistrictTypes(@Param("businessDistrictId") int businessDistrictId);
}
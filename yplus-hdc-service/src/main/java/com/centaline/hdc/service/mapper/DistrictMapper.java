package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.entity.po.criteria.DistrictCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * 行政区
 * */
@Repository
public interface DistrictMapper {
    /**
     * 根据id查找行政区信息
     */
    DistrictPo getById(Integer id);

    /**
     * 添加行政区信息
     */
    Integer insert(DistrictPo t);

    /**
     * 更新行政区信息
     */
    Integer updateById(DistrictPo t);

    /**
     * 搜索行政区
     */
    List<DistrictPo> searchDistrict(DistrictCriteria request);

    /**
     * 根据行政区id列表批量删除行政区
     */
    Integer deleteStation(@Param("id")Integer streetId,@Param("userNo") String userNo,@Param("userName")String userName);

    /**
     * 检查是否重复
     */
    Integer checkDistrictNameRequest(@Param("id")Integer districtId, @Param("name")String districtName, @Param("cityID")Integer cityId);
    
    /**
     * 检查是否可删除
     */
    List<String> checkDelete(@Param("id")Integer districtId);
}
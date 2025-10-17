package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.baseInfo.StreetPo;
import com.centaline.hdc.entity.po.criteria.StreetCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StreetMapper {
    /**
     * 添加街道信息
     */
    Integer insert(StreetPo t);

    /**
     * 更新街道信息
     */
    Integer updateById(StreetPo t);

    /**
     * 根据id查找街道信息
     */
    StreetPo getById(@Param("id") Integer integer);

    /**
     * 搜索街道
     */
    List<StreetPo> searchStreet(StreetCriteria request);

    /**
     * 检查是否重复
     */
    Integer checkStreetName(@Param("id") Integer id, @Param("name") String name, @Param("cityID") Integer cityID);

    /**
     * 根据街道id列表批量删除街道
     */
    Integer deleteStreetById(@Param("id") Integer streetId);
}

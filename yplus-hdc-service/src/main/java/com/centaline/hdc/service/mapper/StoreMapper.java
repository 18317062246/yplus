package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.baseInfo.StorePo;
import com.centaline.hdc.entity.po.criteria.StoreCriteria;
import com.centaline.hdc.entity.po.estate.EstateStorePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreMapper {
    /**
     * 添加门店信息
     */
    Integer insert(StorePo t);

    /**
     * 更新门店信息
     */
    Integer updateById(StorePo t);

    /**
     * 根据id查找门店信息
     */
    StorePo getById(@Param("id") Integer integer);

    /**
     * 搜索门店
     */
    List<StorePo> searchStore(StoreCriteria request);

    /**
     * 检查是否重复
     */
    Integer checkStoreName(@Param("id") Integer id,@Param("name") String name,@Param("cityID") Integer cityID);

    /**
     * 根据门店id列表批量删除门店
     */
    Integer deleteStore(@Param("id")Integer storeId);

    /**
     * 获取关联房源
     */
    List<EstateStorePo> getStoreEstateRelation(@Param("id")Integer id);
}

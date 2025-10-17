package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.entity.po.criteria.GscopeCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GscopeMapper {
    /**
     * 添加板块信息
     */
    Integer insert(GscopePo t);
    /**
     * 更新板块信息
     */
    Integer updateById(GscopePo t);
    /**
     * 根据板块id列表批量删除板块
     */
    Integer deleteGscope(@Param("id") Integer storeId,@Param("userNo")String userNo,@Param("userName")String userName);
    /**
     * 根据id查找板块信息
     */
    GscopePo getById(@Param("id") Integer integer);
    /**
     * 搜索板块
     */
    List<GscopePo> searchGscope(GscopeCriteria request);
    /**
     * 检查是否可删除
     */
    List<String> checkDelete(@Param("id") Integer gscopeID);
    /**
     * 通过行政区ID获取板块
     */
    Integer getByDistrictAndGscope(@Param("districtId") Integer districtId, @Param("gscopeId") Integer gscopeId, @Param("gscopeName") String gscopeName);

    /**
     *
     */
    List<GscopePo> getGScopeByDistrictId(GscopeCriteria request);
}

package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.baseInfo.StationPo;
import com.centaline.hdc.entity.po.criteria.StationCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StationMapper {
    /**
     * 添加地铁点信息
     */
    Integer insert(StationPo t);
    
    /**
     * 更新地铁点信息
     */
    Integer updateById(StationPo t);
    
    /**
     * 根据id查找地铁点信息
     */
    StationPo getById(@Param("id") Integer integer);
    
    /**
     * 搜索地铁点
     */
    List<StationPo> searchStation(StationCriteria request);
    
    /**
     * 根据地铁点id列表批量删除地铁点
     */
    Integer batchDeleteStation(@Param("list")List<Integer> list);
    
    /**
     * 检查是否重复
     */
    Integer checkStationNameRequest(@Param("lineId") Integer lineId,@Param("stationId") Integer stationId,@Param("stationName") String stationName);

    List<StationPo> getByIds(@Param("idList") List<Integer> idList);
}

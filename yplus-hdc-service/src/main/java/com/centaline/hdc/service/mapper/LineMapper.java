package com.centaline.hdc.service.mapper;


import com.centaline.hdc.entity.po.baseInfo.LinePo;
import com.centaline.hdc.entity.po.criteria.LineCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LineMapper {
    /**
     * 根据地铁线ID查找地铁线
     **/
    LinePo getById(@Param("lineID") Integer lineId);

    /**
    * 检查地铁线名字是否存在
    * */
    Integer checkLineName(@Param("lineName") String lineName,@Param("lineId") Integer lineId,@Param("cityId") Integer cytyId);

    /**
     * 添加地铁线信息
     */
    Integer insert(LinePo t);

    /**
     * 根据城市查询地铁线
     */
    Integer getByCityAndLine(LinePo linePo);
    
    /**
     * 更新地铁线信息
     */
    Integer updateById(LinePo t);

    /**
     * 根据地铁线id列表批量删除地铁线
     */
    Integer batchDeleteLine(@Param("list")List<Integer> list);

    /**
     * 数据验证&去重
     */
    List<Integer> filterIds(@Param("list")List<Integer> list);

    /**
     * 搜索地铁线
     */
    List<LinePo> searchByCriteria(LineCriteria request);

    /**
     * 检查是否可删除
     */
    List<String> checkDelete(@Param("list")List<Integer> list);

    /**
     * 根据id批量获取
     * @param list
     * @return
     */
    List<LinePo> selectByIds(@Param("list")List<Integer> list);
}

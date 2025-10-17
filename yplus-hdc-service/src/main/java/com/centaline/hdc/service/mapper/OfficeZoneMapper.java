package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.OfficeZonePo;
import com.centaline.hdc.entity.po.criteria.OfficeZoneCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfficeZoneMapper {

    /**
     * 搜索片区
     */
    List<OfficeZonePo> searchByCriteria(OfficeZoneCriteria criteria);

    /**
     * 判断是否允许删除
     */
    List<String> checkDelete(@Param("officeZoneId") Integer officeZoneId);

    /**
     * 根据id删除 记录用户no和用户名
     */
    Integer markForDelete(@Param("id") Integer id, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 更新片区信息
     */
    Integer updateById(OfficeZonePo t);

    /**
     * 添加片区
     */
    Integer insert(OfficeZonePo t);

    /**
     * 查找单个片区
     */
    OfficeZonePo getById(Integer officeZoneId);

    Integer getByCityAndOfficeZone(@Param("cityId") Integer cityId,
                                   @Param("officeZoneId") Integer officeZoneId,
                                   @Param("officeZoneName") String officeZoneName);

}

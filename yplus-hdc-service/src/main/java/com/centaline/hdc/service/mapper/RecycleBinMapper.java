package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;
import com.centaline.hdc.entity.po.criteria.RecycleBinCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecycleBinMapper {

    /**
     *回收站列表
     */
    List<RecycleBinPo> searchByCriteria(RecycleBinCriteria request);

    /**
     *批量删除回收站
     */
    Integer batchDeleteHouse(@Param("ids") List<Long> houseIdList);

    /**
     *批量恢复回收站
     */
    Integer batchRestoreHouse(@Param("ids") List<Long> houseIdList);

    /**
     * 新增房间是否存在回收站
     */
    List<RecycleBinPo> isHouseExitsRecycle(@Param("buildingId") Long buildingId, @Param("roomNos") List<String> roomNos);
    /**
     * 查找回收站 栋座id或楼盘id-
     * */
    List<RecycleBinPo> searchByEstateIdListAndBuildingIdList(@Param("estateIdList") List<Integer> estateIdList, @Param("buildingIdList") List<Long> buildingIdList);

    List<RecycleBinPo> searchByCriterias(RecycleBinCriteria request);
}

package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;
import com.centaline.hdc.entity.po.criteria.RecycleBinCriteria;
import com.centaline.hdc.service.mapper.RecycleBinMapper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/8 11:14
 */
@Component
@DS("hdc")
public class RecycleBinDao {
    @Resource
    private RecycleBinMapper recycleBinMapper;

    /**
     * 回收站列表
     */
    public PageInfo<RecycleBinPo> searchByCriteria(RecycleBinCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<RecycleBinPo> resultList = recycleBinMapper.searchByCriteria(request);
        PageInfo<RecycleBinPo> pageResult = new PageInfo<RecycleBinPo>(resultList);
        return pageResult;
    }

    /**
     * 回收站列表
     */
    public List<RecycleBinPo> searchByCriterias(RecycleBinCriteria request) {
        request.setOffset(request.getPageIndex() == 1 ? 1:request.getPageIndex() * request.getPageSize());
        request.setLimit(request.getOffset()+ request.getPageSize() - 1);
        List<RecycleBinPo> resultList = recycleBinMapper.searchByCriterias(request);
        return resultList;
    }

    /**
     * 批量删除回收站
     */
    public Integer batchDeleteHouse(List<Long> houseIdList) {
        return recycleBinMapper.batchDeleteHouse(houseIdList);
    }

    /**
     * 新增房间是否存在回收站
     */
    public Integer batchRestoreHouse(List<Long> houseIdList) {
        return recycleBinMapper.batchRestoreHouse(houseIdList);
    }

    /**
     * 新增房间是否存在回收站
     */
    public Boolean isHouseExitsRecycle(Long buildingId, List<String> roomNos) {
        List<RecycleBinPo> recycleBins = recycleBinMapper.isHouseExitsRecycle(buildingId, roomNos);
        return !CollectionUtils.isEmpty(recycleBins);
    }

    /**
     * 查找回收站 栋座id或楼盘id-
     */
    public List<RecycleBinPo> searchByEstateIdListAndBuildingIdList(List<Integer> estateIdList, List<Long> buildingIdList) {
        return recycleBinMapper.searchByEstateIdListAndBuildingIdList(estateIdList, buildingIdList);
    }
}
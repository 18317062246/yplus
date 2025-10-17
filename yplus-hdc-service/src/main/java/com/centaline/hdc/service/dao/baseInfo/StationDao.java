package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.request.station.BatchDeleteStationRequest;
import com.centaline.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.centaline.hdc.entity.po.baseInfo.StationPo;
import com.centaline.hdc.entity.po.criteria.StationCriteria;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.StationMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/8 11:14
 */
@Component
@DS("hdc")
public class StationDao implements IBaseDao<StationPo, Integer> {
    @Resource
    private StationMapper stationMapper;

    /**
     * 添加地铁点信息
     */
    @Override
    public StationPo insert(StationPo t) {
        t.setCreateTime(new Date());
        Integer result = stationMapper.insert(t);
        return result > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    /**
     * 更新地铁点信息
     */
    @Override
    public Integer updateById(StationPo t) {
        return stationMapper.updateById(t);
    }

    /**
     * 根据id查找地铁点信息
     */
    @Override
    public StationPo getById(Integer integer) {
        return stationMapper.getById(integer);
    }

    /**
     * 搜索地铁点
     */
    public PageInfo<StationPo> searchStation(StationCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<StationPo> resultList = stationMapper.searchStation(request);
        PageInfo<StationPo> pageResult = new PageInfo<StationPo>(resultList);
        return pageResult;
    }

    /**
     * 根据地铁点id列表批量删除地铁点
     */
    public Integer batchDeleteStation(BatchDeleteStationRequest request){
        return stationMapper.batchDeleteStation(request.getStationIdList());
    }

    /**
     * 检查是否重复
     */
    public Boolean checkStationNameRequest(CheckStationNameRequest request){
        Integer integer = stationMapper.checkStationNameRequest(request.getLineId(),request.getStationId(),request.getStationName());
        return integer == 0;
    }



    public List<StationPo> getByIds(List<Integer> idList) {
        return stationMapper.getByIds(idList);
    }
}

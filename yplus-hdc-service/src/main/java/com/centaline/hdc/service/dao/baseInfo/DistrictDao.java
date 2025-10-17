package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.dto.request.district.CheckDistrictNameRequest;
import com.centaline.hdc.entity.dto.request.district.DeleteDistrictByIdRequest;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.entity.po.criteria.DistrictCriteria;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.DistrictMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class DistrictDao implements IBaseDao<DistrictPo, Integer> {
    @Resource
    private DistrictMapper districtMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 添加行政区信息
     */
    @Override
    public DistrictPo insert(DistrictPo t) {
        t.setCreateTime(new Date());
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserNo(authorizedUserPo.getUserName());
        Integer insert = districtMapper.insert(t);
        t.setDistrictID(insert);
        return insert > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    /**
     * 更新行政区信息
     */
    @Override
    public Integer updateById(DistrictPo t) {
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserNo(authorizedUserPo.getUserName());
        return districtMapper.updateById(t);
    }

    /**
     * 根据id查找行政区信息
     */
    @Override
    public DistrictPo getById(Integer integer) {
        return districtMapper.getById(integer);
    }


    /**
     * 搜索行政区
     */
    public PageInfo<DistrictPo> searchDistrict(DistrictCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<DistrictPo> resultList = districtMapper.searchDistrict(request);
        PageInfo<DistrictPo> pageResult = new PageInfo<DistrictPo>(resultList);
        return pageResult;
    }

    public List<DistrictPo> getAllDistrict(DistrictCriteria request) {
        return  districtMapper.searchDistrict(request);
    }

    /**
     * 根据行政区id列表批量删除行政区
     */
    public Integer deleteDistrict(DeleteDistrictByIdRequest request){
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return districtMapper.deleteStation(request.getDistrictId(),authorizedUserPo.getUserNo(),authorizedUserPo.getUserName());
    }


    /**
     * 检查是否重复
     */
    public Boolean checkDistrictNameRequest(CheckDistrictNameRequest request){
        Integer integer = districtMapper.checkDistrictNameRequest(request.getDistrictId(),request.getDistrictName(),request.getCityId());
        return integer == 0;
    }

    /**
     * 检查是否可删除
     */
    public List<String> checkDelete(DeleteDistrictByIdRequest request){
        return districtMapper.checkDelete(request.getDistrictId());
    }

}
package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.service.impl.IBaseDao;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.dto.request.gscope.CheckGscopeNameRequest;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.entity.po.criteria.GscopeCriteria;
import com.centaline.hdc.service.mapper.GscopeMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class GscopeDao implements IBaseDao<GscopePo, Integer> {
    @Resource
    private GscopeMapper gscopeMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 添加板块信息
     */
    @Override
    public GscopePo insert(GscopePo t) {
        t.setCreateTime(new Date());
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        int id = gscopeMapper.insert(t);
        t.setGscopeID(id);
        return t;
    }

    /**
     * 根据板块id列表批量删除板块
     */
    @Override
    public Integer markForDelete(Integer integer) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return gscopeMapper.deleteGscope(integer,authorizedUserPo.getUserNo(),authorizedUserPo.getUserName());
    }

    /**
     * 更新板块信息
     */
    @Override
    public Integer updateById(GscopePo t)  {
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        return gscopeMapper.updateById(t);
    }

    /**
     * 根据id查找板块信息
     */
    @Override
    public GscopePo getById(Integer integer) {
        return gscopeMapper.getById(integer);
    }

    /**
     * 检查是否可删除
     */
    public List<String> checkDelete(Integer gscopeID) {
        return gscopeMapper.checkDelete(gscopeID);
    }

    /**
     * 通过行政区ID获取板块
     */
    public Boolean getByDistrictAndGscope(CheckGscopeNameRequest request) {
        Integer byDistrictAndGscope = gscopeMapper.getByDistrictAndGscope(request.getDistrictId(), request.getGscopeId(), request.getGscopeName());
        return byDistrictAndGscope == 0;
    }

    /**
     * 搜索板块
     */
    public PageInfo<GscopePo> searchGscope(GscopeCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<GscopePo> resultList = gscopeMapper.searchGscope(request);
        PageInfo<GscopePo> pageResult = new PageInfo<GscopePo>(resultList);
        return pageResult;
    }

    public List<GscopePo> getGScopeByDistrictId(GscopeCriteria request) {
        List<GscopePo> resultList = gscopeMapper.getGScopeByDistrictId(request);
        return resultList;
    }
}

package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.OfficeZoneMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.baseInfo.OfficeZonePo;
import com.centaline.hdc.entity.po.criteria.OfficeZoneCriteria;
import com.centaline.hdc.service.utils.AuthUserUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class OfficeZoneDao implements IBaseDao<OfficeZonePo, Integer> {

    @Resource
    private OfficeZoneMapper officeZoneMapper;

    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public OfficeZonePo insert(OfficeZonePo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = officeZoneMapper.insert(t);
        t.officeZoneID = id;
        return t;
    }

    @Override
    public Integer markForDelete(Integer id) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return officeZoneMapper.markForDelete(id, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(OfficeZonePo t) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        return officeZoneMapper.updateById(t);
    }

    @Override
    public OfficeZonePo getById(Integer id) {
        return officeZoneMapper.getById(id);
    }

    /**
     * 分页搜索片区
     */
    public PageInfo<OfficeZonePo> searchPageByCriteria(OfficeZoneCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<OfficeZonePo> resultList = officeZoneMapper.searchByCriteria(search);
        PageInfo<OfficeZonePo> pageResult = new PageInfo<OfficeZonePo>(resultList);
        return pageResult;
    }
    /**
     * 搜索片区
     */
    public List<OfficeZonePo> searchByCriteria(OfficeZoneCriteria search) {

        return officeZoneMapper.searchByCriteria(search);
    }

    /**
     * 判断是否允许删除
     */
    public List<String> checkDelete(Integer zoneId) {
        return officeZoneMapper.checkDelete(zoneId);
    }

    /**
     * 根据城市id和名字查找片区总数
     */
    public Integer getByCityAndOfficeZone(Integer cityId, Integer officeZoneId, String officeZoneName) {
        return officeZoneMapper.getByCityAndOfficeZone(cityId, officeZoneId, officeZoneName);
    }
}


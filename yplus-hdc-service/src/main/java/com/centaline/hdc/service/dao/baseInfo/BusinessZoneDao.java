package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import com.centaline.hdc.entity.po.criteria.BusinessZoneCriteria;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.BusinessZoneMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class BusinessZoneDao implements IBaseDao<BusinessZonePo, Integer> {

    @Resource
    private BusinessZoneMapper businessZoneMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public BusinessZonePo insert(BusinessZonePo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();

        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = businessZoneMapper.insert(t);
        t.zoneID = id;
        return t;
    }

    @Override
    public Integer markForDelete(Integer id) {

        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return businessZoneMapper.markForDelete(id, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(BusinessZonePo t) {

        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        return businessZoneMapper.updateById(t);
    }

    @Override
    public BusinessZonePo getById(Integer id) {
        return businessZoneMapper.getById(id);
    }

    /**
     * 根据城市id和名字查找片区总数
     */
    public Integer getByCityAndBusinessZone(Integer cityId,Integer businessZoneId, String businessZoneName) {
        return businessZoneMapper.getByCityAndBusinessZone(cityId, businessZoneId, businessZoneName);
    }

    /**
     * 搜索片区
     */
    public PageInfo<BusinessZonePo> searchByCriteria(BusinessZoneCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BusinessZonePo> resultList = businessZoneMapper.searchByCriteria(search);
        PageInfo<BusinessZonePo> pageResult = new PageInfo<BusinessZonePo>(resultList);
        return pageResult;
    }

    /**
     * 判断是否允许删除
     */
    public List<String> checkDelete(Integer zoneId) {
        return businessZoneMapper.checkDelete(zoneId);
    }

}


package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.baseInfo.OfficeDistrictPo;
import com.centaline.hdc.entity.po.criteria.OfficeDistrictCriteria;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.OfficeDistrictMapper;
import com.centaline.hdc.service.utils.AuthUserUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class OfficeDistrictDao implements IBaseDao<OfficeDistrictPo, Integer> {
    @Resource
    private OfficeDistrictMapper officeDistrictMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public OfficeDistrictPo insert(OfficeDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = officeDistrictMapper.insert(t);
        t.setOfficeDistrictID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return officeDistrictMapper.markForDelete(integer, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(OfficeDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        return officeDistrictMapper.updateById(t);
    }

    @Override
    public OfficeDistrictPo getById(Integer integer) {
        return officeDistrictMapper.getById(integer);
    }

    /**
     * 搜索片区
     */
    public List<OfficeDistrictPo> searchByCriteria(OfficeDistrictCriteria search) {
        return officeDistrictMapper.searchByCriteria(search);
    }

    /**
     * 检查能否删除
     */
    public Integer checkDelete(Integer id) {
        return officeDistrictMapper.checkDelete(id);
    }

    /**
     * 检查能否添加
     */
    public Integer checkName(String name, Integer id) {
        return officeDistrictMapper.checkName(name, id);
    }
}

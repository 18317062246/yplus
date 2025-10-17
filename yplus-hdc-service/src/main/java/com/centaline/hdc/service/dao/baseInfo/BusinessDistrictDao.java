package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.centaline.hdc.entity.po.criteria.BusinessDistrictCriteria;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.BusinessDistrictMapper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Component
@DS("hdc")
public class BusinessDistrictDao implements IBaseDao<BusinessDistrictPo, Integer> {
    @Resource
    private BusinessDistrictMapper businessDistrictMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public BusinessDistrictPo insert(BusinessDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = businessDistrictMapper.insert(t);
        if(!CollectionUtils.isEmpty(t.getDistrictTypes())) {
            businessDistrictMapper.insertBatchUpdateBusinessDistrictDistrictType(id, t.getDistrictTypes());
        }
        t.setBusinessDistrictID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();

        return businessDistrictMapper.markForDelete(integer,authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(BusinessDistrictPo t) {
        t.setCreateTime(new Date());

        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        if(!CollectionUtils.isEmpty(t.getDistrictTypes())) {
            businessDistrictMapper.deleteBatchUpdateBusinessDistrictDistrictType(t.getBusinessDistrictID());
            businessDistrictMapper.insertBatchUpdateBusinessDistrictDistrictType(t.getBusinessDistrictID(), t.getDistrictTypes());
        }
        return businessDistrictMapper.updateById(t);
    }

    @Override
    public BusinessDistrictPo getById(Integer integer) {
        BusinessDistrictPo businessDistrictPo = businessDistrictMapper.getById(integer);
        if (Objects.isNull(businessDistrictPo)) {
            businessDistrictPo = new BusinessDistrictPo();
        }
        businessDistrictPo.setDistrictTypes(businessDistrictMapper.selectBusinessDistrictDistrictType(integer));
        return businessDistrictPo;
    }

    /**
     * 搜索片区
     */
    public List<BusinessDistrictPo> searchByCriteria(BusinessDistrictCriteria search) {
        return businessDistrictMapper.searchByCriteria(search);
    }
    /**
     * 搜索片区
     */
    public PageInfo<BusinessDistrictPo> searchByCriteriaForPage(BusinessDistrictCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BusinessDistrictPo> resultList = businessDistrictMapper.searchByCriteria(search);
        PageInfo<BusinessDistrictPo> pageResult = new PageInfo<BusinessDistrictPo>(resultList);
        return pageResult;
    }



    /**
     * 检查能否删除
     */
    public Integer checkDelete(Integer id) {
        return businessDistrictMapper.checkDelete(id);
    }

    /**
     * 检查能否添加
     */
    public Integer checkName(String name, Integer id) {
        return businessDistrictMapper.checkName(name, id);
    }

    public List<EnumItemPo> selectDistrictTypes(int businessDistrictId) {
        return businessDistrictMapper.selectDistrictTypes(businessDistrictId);
    }
}

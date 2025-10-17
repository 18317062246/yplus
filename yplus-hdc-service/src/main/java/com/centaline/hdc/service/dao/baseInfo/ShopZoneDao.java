package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.ShopZoneMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;
import com.centaline.hdc.entity.po.criteria.ShopZoneCriteria;
import com.centaline.hdc.service.utils.AuthUserUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class ShopZoneDao implements IBaseDao<ShopZonePo, Integer> {

    @Resource
    private ShopZoneMapper shopZoneMapper;
    
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public ShopZonePo insert(ShopZonePo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = shopZoneMapper.insert(t);
        t.shopZoneID = id;
        return t;
    }

    @Override
    public Integer markForDelete(Integer id) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return shopZoneMapper.markForDelete(id, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(ShopZonePo t) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        return shopZoneMapper.updateById(t);
    }

    @Override
    public ShopZonePo getById(Integer id) {
        return shopZoneMapper.getById(id);
    }

    /**
     * 判断是否允许删除
     */
    public List<String> checkDelete(Integer shopZoneId) {
        return shopZoneMapper.checkDelete(shopZoneId);
    }

    /**
     * 根据城市id和名字查找片区总数
     */
    public Integer getByCityAndShopZone(Integer cityId, Integer shopZoneId, String shopZoneName) {
        return shopZoneMapper.getByCityAndShopZone(cityId, shopZoneId, shopZoneName);
    }

    /**
     * 搜索片区
     */
    public PageInfo<ShopZonePo> searchPageByCriteria(ShopZoneCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<ShopZonePo> resultList = shopZoneMapper.searchByCriteria(search);
        PageInfo<ShopZonePo> pageResult = new PageInfo<ShopZonePo>(resultList);
        return pageResult;
    }

    public List<ShopZonePo> searchByCriteria(ShopZoneCriteria search) {
        return shopZoneMapper.searchByCriteria(search);
    }
}


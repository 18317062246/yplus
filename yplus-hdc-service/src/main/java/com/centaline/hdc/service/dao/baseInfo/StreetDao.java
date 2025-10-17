package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.dto.request.store.CheckStreetNameRequest;
import com.centaline.hdc.entity.dto.request.street.DeleteStreetByIdRequest;
import com.centaline.hdc.entity.po.baseInfo.StreetPo;
import com.centaline.hdc.entity.po.criteria.StreetCriteria;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.StreetMapper;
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
public class StreetDao implements IBaseDao<StreetPo, Integer> {
    @Resource
    private StreetMapper streetMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 添加街道信息
     */
    @Override
    public StreetPo insert(StreetPo t) {
        t.setCreateTime(new Date());

        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setCreateUserNo(authorizedUserPo.getUserNo());
        t.setCreateUserName(authorizedUserPo.getUserName());
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        Integer insert = streetMapper.insert(t);
        t.setStreetID(insert);
        return insert > 0 ? t : null;
    }


    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    /**
     * 更新街道信息
     */
    @Override
    public Integer updateById(StreetPo t) {
        t.setUpdateTime(new Date());

        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        return streetMapper.updateById(t);
    }

    /**
     * 根据id查找街道信息
     */
    @Override
    public StreetPo getById(Integer integer) {
        StreetPo byId = streetMapper.getById(integer);
        return byId;
    }

    /**
     * 搜索街道
     */
    public PageInfo<StreetPo> searchStreet(StreetCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<StreetPo> resultList = streetMapper.searchStreet(request);
        PageInfo<StreetPo> pageResult = new PageInfo<StreetPo>(resultList);
        return pageResult;
    }

    /**
     * 根据街道id列表删除街道
     */
    public Integer deleteStreetById(DeleteStreetByIdRequest request){
        return streetMapper.deleteStreetById(request.getStreetId());
    }

    /**
     * 检查是否重复
     */
    public Boolean checkStreetName(CheckStreetNameRequest request){
        Integer integer = streetMapper.checkStreetName(request.getStreetId(),request.getStreetName(),request.getCityID());
        if(integer > 0){
            return false;
        }else{
            return true;
        }
    }
}

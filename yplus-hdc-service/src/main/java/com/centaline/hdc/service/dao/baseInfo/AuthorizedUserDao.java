package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.AuthorizedUserMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@DS("hdc")
public class AuthorizedUserDao implements IBaseDao<AuthorizedUserPo, String> {

    @Resource
    private AuthorizedUserMapper authorizedUserMapper;

    @Override
    public AuthorizedUserPo insert(AuthorizedUserPo t) {
        return null;
    }

    @Override
    public Integer markForDelete(String id) {
        return 0;
    }

    @Override
    public Integer updateById(AuthorizedUserPo t) {
        return authorizedUserMapper.updateUserInfoById(t);
    }

    @Override
    public AuthorizedUserPo getById(String userNo) {
        return authorizedUserMapper.getById(userNo);
    }
}

package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorizedUserMapper {
    /**
     * 获取用户信息
     * */
    AuthorizedUserPo getById(@Param("userNo") String userNo);
    /**
    * 修改用户信息
    * */
    Integer updateUserInfoById(AuthorizedUserPo po);
}

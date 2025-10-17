package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.GetAuthorizeUserByIdRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.UpdateUserInfoByIdRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.response.AuthorizedUserResponse;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;

import java.util.HashMap;
/**
 * HDC 用户相关服务
 * */
public interface IAuthorizedUserDubboService {

    /**
     * 根据UserNo获取用户信息
     */
    DataResult<AuthorizedUserResponse> getAuthorizeUserById(GetAuthorizeUserByIdRequest request);

    /**
     * 用户登录，返回token
     */
    DataResult<String> login(AuthorizeUserLoginRequest request);

    /**
     * 修改用户信息
     */
    DataResult<Boolean> updateUserInfoById(UpdateUserInfoByIdRequest request);

    /**
     * 验证是否拥有权限 权限代码参见 https://docs.qq.com/sheet/DV1dBSm15Wm1Ubk1H?tab=pp1nhw
     */
    DataResult<HashMap<String, Boolean>> verifyPermissions(VerifyPermissionsRequest request);

    /**
     * 验证是否拥有权限 权限代码参见 https://docs.qq.com/sheet/DV1dBSm15Wm1Ubk1H?tab=pp1nhw
     */
    DataResult<AuthorizedUserPo> getCurrentUser();
}
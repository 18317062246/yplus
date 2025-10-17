package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.GetAuthorizeUserByIdRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.UpdateUserInfoByIdRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.response.AuthorizedUserResponse;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import com.centaline.hdc.service.service.baseInfo.AuthorizedUserService;
import com.centaline.hdc.service.utils.AuthUserUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/*
* 用户
* */
@Slf4j
@Controller
@RequestMapping("authorizedUser")
@Api(tags = "用户")
public class AuthorizedUserController {

    @Autowired
    private AuthorizedUserService authorizedUserService;
    @Autowired
    private APermissionService aPermissionService;
    @Autowired
    private AuthUserUtils authUserUtils;

    @ApiOperation(value = "根据UserNo获取用户信息")
    @PostMapping("getAuthorizeUserById")
    @ResponseBody
    public DataResult<AuthorizedUserResponse> getAuthorizeUserById(@RequestBody GetAuthorizeUserByIdRequest request) {
        return DataResult.Success(authorizedUserService.getAuthorizeUserById(request));
    }

    @ApiOperation(value = "用户登录，返回token")
    @PostMapping("login")
    @ResponseBody
    public DataResult<String> login(@RequestBody AuthorizeUserLoginRequest request) {
        String token = authorizedUserService.login(request);
        if (StringUtils.isNotEmpty(token)) {
            return DataResult.Success(token);
        }
        return DataResult.Fail(ResultCode.WrongUserMameAndPassword, ResultCode.WrongUserMameAndPassword.getMessage());
    }

    @ApiOperation(value = "修改用户信息")
    @PostMapping("updateUserInfoById")
    @ResponseBody
    public DataResult<Boolean> updateUserInfoById(@RequestBody UpdateUserInfoByIdRequest request) {
        return DataResult.Success(authorizedUserService.updateUserInfoById(request));
    }

    @ApiOperation(value = "验证是否拥有权限 权限代码参见 https://docs.qq.com/sheet/DV1dBSm15Wm1Ubk1H?tab=pp1nhw")
    @PostMapping("verifyPermissions")
    @ResponseBody
    public DataResult<HashMap<String, Boolean>> verifyPermissions(@RequestBody VerifyPermissionsRequest request) {
        return DataResult.Success(aPermissionService.verifyPermissionsList(request.getCodes()));
    }

    @ApiOperation(value = "获取当前登录人信息")
    @PostMapping("getCurrentUser")
    @ResponseBody
    public DataResult<AuthorizedUserPo> getCurrentUser() {
        AuthorizedUserPo userPo = authUserUtils.getCurrentUserInfo();
        return DataResult.Success(userPo);
    }
}
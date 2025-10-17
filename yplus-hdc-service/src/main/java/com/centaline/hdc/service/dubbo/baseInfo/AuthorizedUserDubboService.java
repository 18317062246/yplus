package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.GetAuthorizeUserByIdRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.UpdateUserInfoByIdRequest;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.response.AuthorizedUserResponse;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.service.baseInfo.AuthorizedUserService;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
@DubboService(interfaceClass = IAuthorizedUserDubboService.class)
public class AuthorizedUserDubboService implements IAuthorizedUserDubboService {
    @Autowired
    private AuthorizedUserService authorizedUserService;
    @Autowired
    private APermissionService aPermissionService;
    @Autowired
    private AuthUserUtils authUserUtils;

    @Override
    public DataResult<AuthorizedUserResponse> getAuthorizeUserById(GetAuthorizeUserByIdRequest request) {
        return DataResult.Success(authorizedUserService.getAuthorizeUserById(request));
    }

    @Override
    public DataResult<String> login(AuthorizeUserLoginRequest request) {
        String atoken=RpcContext.getContext().getAttachment(ConstantUtils.A_TOKEN);
        String token1=RpcContext.getContext().getAttachment(ConstantUtils.WEB_TOKEN);
        System.out.println(atoken+token1);
        String token = authorizedUserService.login(request);
        if (StringUtils.isNotEmpty(token)) {
            return DataResult.Success(token);
        }
        return DataResult.Fail(ResultCode.WrongUserMameAndPassword, ResultCode.WrongUserMameAndPassword.getMessage());
    }

    @Override
    public DataResult<Boolean> updateUserInfoById(UpdateUserInfoByIdRequest request) {
        return DataResult.Success(authorizedUserService.updateUserInfoById(request));
    }

    @Override
    public DataResult<HashMap<String, Boolean>> verifyPermissions(VerifyPermissionsRequest request) {
        return DataResult.Success(aPermissionService.verifyPermissionsList(request.getCodes()));
    }

    @Override
    public DataResult<AuthorizedUserPo> getCurrentUser() {
        AuthorizedUserPo userPo = authUserUtils.getCurrentUserInfo();
        AuthorizedUserPo result = new AuthorizedUserPo();
        if (userPo != null) {
            BeanUtils.copyProperties(userPo, result);
            if (StringUtils.isNotEmpty(userPo.getUserKeyId())) {
                LoginUserRpcDto userRpcDto = aPermissionService.queryLoginUserInfo(userPo.getUserKeyId());
                if (userRpcDto != null) {
                    result.setDepartmentName(userRpcDto.getDepartmentName());
                    result.setDepartmentNo(userRpcDto.getDepartmentNo());
                    result.setRoleName(userRpcDto.getRoleName());
                    result.setEmployeeNo(userRpcDto.getEmployeeNo());
                    result.setBusinessType(userRpcDto.getBusinessType().getCode());
                }
            }
        }
        return DataResult.Success(result);
    }
}

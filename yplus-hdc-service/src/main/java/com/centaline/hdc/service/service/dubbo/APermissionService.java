package com.centaline.hdc.service.service.dubbo;

import com.alibaba.fastjson.JSON;
import com.centaline.aplus.securitycenter.SecurityCenterDataResult;
import com.centaline.aplus.securitycenter.permission.dto.CheckPermissionResultDto;
import com.centaline.aplus.securitycenter.permission.query.VerifyPermissionQry;
import com.centaline.aplus.securitycenter.permission.service.PermissionService;
import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import com.centaline.aplus.securitycenter.user.service.UserService;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.utils.ConstantUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * A+ 权限服务
 * https://docs.qq.com/sheet/DV1dBSm15Wm1Ubk1H?tab=pp1nhw
 * http://centa-space.centaline.com.cn/login?redirect=%2Fhome
 * */
@Service
@Slf4j
public class APermissionService {

    @Autowired
    private AuthUserUtils authUserUtils;
    @Autowired
    private ServiceAppConfig serviceAppConfig;


    @DubboReference(interfaceClass = PermissionService.class, registry = ConstantUtils.SECURITY_CENTER)
    private PermissionService permissionService;
    @DubboReference(interfaceClass = UserService.class, registry = ConstantUtils.SECURITY_CENTER)
    private UserService userService;

    public Boolean verifyPermissions(String code) {
        if (StringUtils.isEmpty(code)) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        AuthorizedUserPo userPo = authUserUtils.getCurrentUserInfo();
        if (!serviceAppConfig.verifyPermission) {
            return true;
        } else if (StringUtils.isEmpty(userPo.getUserKeyId())) {
            return false;
        }
        List<String> codes = new ArrayList<>();
        codes.add(code);
        VerifyPermissionQry var1 = new VerifyPermissionQry();
        var1.setUserKeyId(userPo.getUserKeyId());
        var1.setRoleKeyId(userPo.getRoleKeyId());
        var1.setPermissionCodes(codes);
        var1.setCorporationKeyId(userPo.getCorporationKeyId());
        log.info("获取权限verifyPermissions接口参数：{}", JSON.toJSON(var1));
        SecurityCenterDataResult<List<CheckPermissionResultDto>> result = permissionService.verifyPermissions(var1);
        if (result.getFlag() == false || CollectionUtils.isEmpty(result.getData())) {
            log.error("verifyPermissions接口错误信息：{}", result.getErrorMessage());
            return false;
        }
        return result.getData().get(0).getIsAllowed();
    }

    public HashMap<String, Boolean> verifyPermissionsList(List<String> codes) {
        if (CollectionUtils.isEmpty(codes)) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        AuthorizedUserPo userPo = authUserUtils.getCurrentUserInfo();
        HashMap<String, Boolean> resultMap = new HashMap<>();
        if (!serviceAppConfig.verifyPermission) {
            codes.forEach(x -> {
                resultMap.put(x, true);
            });
            return resultMap;
        } else if (StringUtils.isEmpty(userPo.getUserKeyId())) {
            //开启权限 无用户KEY 是从HDC登录 不给予权限
            codes.forEach(x -> {
                resultMap.put(x, false);
            });
            return resultMap;
        }
        VerifyPermissionQry var1 = new VerifyPermissionQry();
        var1.setUserKeyId(userPo.getUserKeyId());
        var1.setRoleKeyId(userPo.getRoleKeyId());
        var1.setPermissionCodes(codes);
        var1.setCorporationKeyId(userPo.getCorporationKeyId());
        SecurityCenterDataResult<List<CheckPermissionResultDto>> result = permissionService.verifyPermissions(var1);
        if (result.getFlag() == false || CollectionUtils.isEmpty(result.getData())) {
            log.error("verifyPermissions接口错误信息：{}", result.getErrorMessage());
            codes.forEach(x -> {
                resultMap.put(x, false);
            });
            return resultMap;
        }
        result.getData().forEach(x -> {
            resultMap.put(x.getPermissionCode(), x.getIsAllowed());
        });
        return resultMap;
    }

    /**
     * 根据userKey 获取当前登录用户信息
     *
     * @param
     * @return
     * @author xingyk@centaline.com.cn
     * @date 2022/6/18 12:20
     */
    public LoginUserRpcDto queryLoginUserInfo(String userKey) {
        SecurityCenterDataResult<LoginUserRpcDto> result = userService.queryLoginUserInfo(userKey);
        if (result.getFlag() != null && result.getFlag()) {
            return result.getData();
        }
        return null;
    }
}
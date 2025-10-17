package com.centaline.hdc.web.controller;

import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;

@Controller
@RequestMapping("/authorizeduser")
public class AuthorizedUserController {

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @PostMapping("/verifypermissions")
    @ResponseBody
    public DataResult<HashMap<String, Boolean>> verifyPermissions(@RequestBody VerifyPermissionsRequest request) {
        return authorizedUserDubboService.verifyPermissions(request);
    }
}

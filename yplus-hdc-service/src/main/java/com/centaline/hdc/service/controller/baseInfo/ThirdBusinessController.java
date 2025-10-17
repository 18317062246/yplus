package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.service.service.baseInfo.ThirdBusinessService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 第三方业务
 * */
@Slf4j
@Controller
@RequestMapping("thirdbusiness")
@Api(tags="第三方业务")
public class ThirdBusinessController {
    @Autowired
    private ThirdBusinessService thirdBusinessService;

    /**
     * 获取安居客Token
     */
    @ApiOperation(value = "获取安居客Token")
    @PostMapping("getAnjukeToken")
    @ResponseBody
    public DataResult<String> getAnjukeToken() {
        return DataResult.Success(thirdBusinessService.getAnjukeToken());
    }


    /**
     * 获取A+ 菜单
     * http://10.6.1.163:18099/aplus-security/doc.html#/1.0/%E7%94%A8%E6%88%B7%E8%AE%A4%E8%AF%81%E7%AE%A1%E7%90%86/getNavigationUsingPOST
     */
    @ApiOperation(value = "获取A+ 菜单")
    @PostMapping("getNavigationForAplus")
    @ResponseBody
    public AplusDataResult<List<NavigationResponse>> getNavigationForAplus() {
        return thirdBusinessService.getNavigationForAplus();
    }

    /**
     * A+ 退出登录
     * http://10.6.1.163:18099/aplus-security/doc.html#/1.0/%E7%94%A8%E6%88%B7%E8%AE%A4%E8%AF%81%E7%AE%A1%E7%90%86/getNavigationUsingPOST
     */
    @ApiOperation(value = " A+ 退出登录")
    @PostMapping("loginForAplus")
    @ResponseBody
    public AplusDataResult<Boolean> loginForAplus() {
        return thirdBusinessService.loginForAplus();
    }
}
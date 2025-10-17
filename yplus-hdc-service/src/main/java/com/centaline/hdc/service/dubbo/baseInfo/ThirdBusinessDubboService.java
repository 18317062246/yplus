package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.service.service.baseInfo.ThirdBusinessService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 第三方服务
 * */
@Component
@DubboService(interfaceClass = IThirdBusinessDubboService.class)
public class ThirdBusinessDubboService implements IThirdBusinessDubboService {
    @Autowired
    private ThirdBusinessService thirdBusinessService;

    /**
     * 获取安居客Token
     */
    @Override
    public DataResult<String> getAnjukeToken() {
        return DataResult.Success(thirdBusinessService.getAnjukeToken());
    }

    @Override
    public AplusDataResult<List<NavigationResponse>> getNavigationForAplus() {
        return thirdBusinessService.getNavigationForAplus();
    }

    /**
     * A+ 退出登录
     * http://10.6.1.163:18099/aplus-security/doc.html#/1.0/%E7%94%A8%E6%88%B7%E8%AE%A4%E8%AF%81%E7%AE%A1%E7%90%86/getNavigationUsingPOST
     */
    @Override
    public AplusDataResult<Boolean> loginForAplus() {
        return thirdBusinessService.loginForAplus();
    }
}
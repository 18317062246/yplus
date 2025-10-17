package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.ThirdBusinessDao;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.service.utils.RestTemplateUtils;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * 第三方业务相关服务
 * */
@Service
public class ThirdBusinessService {
    @Autowired
    private ThirdBusinessDao thirdBusinessDao;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    @Autowired
    private AuthUserUtils authUserUtils;
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    /**
     * A+退出登录
     */
    private static final String APLUS_LOGIN_OUT = "/aplus-security/api/aplus/auth/logout";
    /**
     * A+ 菜单
     */
    private static final String APLUS_NAVIGATION = "/aplus-security/api/aplus/auth/navigation";

    /**
     * 获取安居客Token
     */
    public String getAnjukeToken() {
        return thirdBusinessDao.getAnjukeToken();
    }

    /**
     * 获取A+ 菜单
     * http://10.6.1.163:18099/aplus-security/doc.html#/1.0/%E7%94%A8%E6%88%B7%E8%AE%A4%E8%AF%81%E7%AE%A1%E7%90%86/getNavigationUsingPOST
     */
    public AplusDataResult<List<NavigationResponse>> getNavigationForAplus() {
        String token = authUserUtils.getTokenForHeader();
        AplusDataResult<List<NavigationResponse>> result = new AplusDataResult<>();
        if (StringUtils.isEmpty(token)) {
            //不是从A+登录
            result.setCode(200);
            return new AplusDataResult<>();
        }
        HashMap map = new HashMap();
        map.put(ConstantUtils.A_TOKEN, token);
        result = restTemplateUtils.postForm(serviceAppConfig.aplusDomain + APLUS_NAVIGATION, null,
                result.getClass(), map);
        return result;
    }

    /**
     * A+ 退出登录
     * http://10.6.1.163:18099/aplus-security/doc.html#/1.0/%E7%94%A8%E6%88%B7%E8%AE%A4%E8%AF%81%E7%AE%A1%E7%90%86/getNavigationUsingPOST
     */
    public AplusDataResult<Boolean> loginForAplus() {
        String token = authUserUtils.getTokenForHeader();
        AplusDataResult<Boolean> result = new AplusDataResult<>();
        if (StringUtils.isEmpty(token)) {
            //不是从A+登录
            result.setCode(200);
            result.setData(true);
            return new AplusDataResult<>();
        }
        HashMap map = new HashMap();
        map.put(ConstantUtils.A_TOKEN, token);
        map.put("appId", "516E8EAF66671FC4");
        result = restTemplateUtils.postForm(serviceAppConfig.aplusDomain + APLUS_LOGIN_OUT, null,
                result.getClass(), map);
        return result;
    }
}

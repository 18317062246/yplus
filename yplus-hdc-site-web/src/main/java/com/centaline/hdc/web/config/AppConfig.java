package com.centaline.hdc.web.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
public class AppConfig {
    @Value("${hdc.cookie.MaxAge}")
    private int cookieMaxAge;
    @Value("${hdc.cookie.Secure}")
    private boolean cookieSecure;
    @Value("${hdc.cityInfo.id}")
    private int cityInfoId;
    /**
     *  上海隐藏掉 商业,写字楼 战区,片区
     *  上海 住宅战区改名为城区,住宅片区改名为片区
     *  上海调整栋座地址为下拉必填选项
     *  上海城区隐藏房源类型
     * */
    @Value("${hdc.server.city.shortename}")
    private String cityInfoName;

    @Value("${hdc.anjk.serverurl}")
    private String anjkServerUrl;

    @Value("${hdc.anjk.clientID}")
    private String anjkClientID;
    @Value("${hdc.login.url}")
    private String loginUrl;
    @Value("${hdc.remove.cookieName}")
    private String cookieName;
    /**
     * 是否是上海
     * */
    public Boolean isShangHai() {
        return this.cityInfoName.equals("sh");
    }
    /**
     * 是否是深圳
     * */
    public Boolean isShenZhen() {
        return this.cityInfoName.equals("sz");
    }

}

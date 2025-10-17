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

    @Value("${hdc.anjk.serverurl}")
    private String anjkServerUrl;

    @Value("${hdc.anjk.clientID}")
    private String anjkClientID;
    @Value("${hdc.login.url}")
    private String loginUrl;
    @Value("${hdc.remove.cookieName}")
    private String cookieName;

    @Value("${business.sensitive}")
    private String sensitive;
}

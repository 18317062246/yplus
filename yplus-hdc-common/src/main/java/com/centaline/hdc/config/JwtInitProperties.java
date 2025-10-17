package com.centaline.hdc.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;


@Data
@Configuration
public class JwtInitProperties {
    @Value("${hdc.jwt.secret}")
    private String secret;
    @Value("${hdc.jwt.expire}")
    private Integer expire;
    //版本号
    private String version;

    @Value("${ajwt.secret}")
    public String A_JWT_SECRET;
    /**
     * A+ token 前缀
     */
    @Value("${ajwt.token-prefix}")
    public String A_JWT_TOKEN_PREFIX;
    /**
     * A+ token 前缀
     */
    @Value("${ajwt.token-prefix-replace}")
    public String A_JWT_TOKEN_PREFIX_REPLACE;

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public Integer getExpire() {
        return expire;
    }

    public void setExpire(Integer expire) {
        this.expire = expire;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
package com.centaline.hdc.service.service.dubbo;

import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Jwt服务类
 * @author xingyk
 */
@Service
@Slf4j
public class JwtAService {
    private static final String CLAIM_KEY_USER_KEY = "userKey";
    @Value("${ajwt.secret}")
    private String secret;

    @Autowired
    private APermissionService aPermissionService;

    /**
     * 获取token中的用户信息
     *
     * @param token
     * @return
     */
    public LoginUserRpcDto getUserFromToken(String token) {
        LoginUserRpcDto identity = null;
        try {
            final Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                String userKey = claims.get(CLAIM_KEY_USER_KEY).toString();
                if (StringUtils.isEmpty(userKey)) {
                    return identity;
                }
                identity = aPermissionService.queryLoginUserInfo(userKey);
                if (identity == null) {
                    log.error("aPermissionService.queryLoginUserInfo 获取为空{}", userKey);
                }
            }
        } catch (Exception e) {
            identity = null;
            log.error("aPermissionService.queryLoginUserInfo 获取失败{}", e.getMessage().toString());
        }
        return identity;
    }
    /**
     *  验证a+ token 是否有效
     *
     * @param token
     * @return
     */
    public boolean checkAplusUserToken(String token) {
        try {
            final Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                String userKey = claims.get(CLAIM_KEY_USER_KEY).toString();
                if (!StringUtils.isEmpty(userKey)) {
                    return true;
                }
            }
        } catch (Exception e) {
            log.error("aPermissionService.queryLoginUserInfo 获取失败{}", e.getMessage().toString());
        }
        return false;
    }

    /**
     * 从token中取出jwt的负载信息
     *
     * @param
     * @return
     * @author xingyk@centaline.com.cn
     * @date 2021/12/31 10:03
     */
    private Claims getClaimsFromToken(String token) {
        Claims claims;
        try {
            claims = Jwts.parser()
                    .setSigningKey(secret)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            claims = null;
            log.info("JWT格式验证失败{}", token);
        }
        return claims;
    }
}
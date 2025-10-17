package com.centaline.hdc.utils;

import com.centaline.hdc.entity.constants.JwtConstants;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.joda.time.DateTime;

public class JwtUtils {
    /**
     * 私钥加密token
     *
     * @param userInfo      载荷中的数据
     * @param secret        私钥
     * @param expireMinutes 过期时间，单位秒
     * @return
     * @throws Exception
     */
    public static String generateToken(AuthorizedUserPo userInfo, String secret, int expireMinutes) throws Exception {
        return Jwts.builder()
                .claim(JwtConstants.JWT_KEY_USER_NAME, userInfo.getUserName())
                .claim(JwtConstants.JWT_KEY_USER_NO, userInfo.getUserNo())
                .setExpiration(DateTime.now().plusMinutes(expireMinutes).toDate())
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }


    /**
     * 公钥解析token
     *
     * @param token     用户请求中的token
     * @param publicKey 公钥
     * @return
     * @throws Exception
     */
    private static Jws<Claims> parserToken(String token, String publicKey) {
        return Jwts.parser().setSigningKey(publicKey).parseClaimsJws(token);
    }

    /**
     * 公钥解析token
     *
     * @param token     用户请求中的token
     * @param publicKey 公钥字节数组
     * @return
     * @throws Exception
     */
    private static Jws<Claims> parserToken(String token, byte[] publicKey) throws Exception {
        return Jwts.parser().setSigningKey(RsaUtils.getPublicKey(publicKey))
                .parseClaimsJws(token);
    }

    /**
     * 获取token中的用户信息
     *
     * @param token     用户请求中的令牌
     * @param publicKey 公钥
     * @return 用户信息
     * @throws Exception
     */
    public static AuthorizedUserPo getInfoFromToken(String token, String publicKey) throws Exception {
        Jws<Claims> claimsJws = parserToken(token, publicKey);
        Claims body = claimsJws.getBody();
        return new AuthorizedUserPo(
                ObjectUtils.toString(body.get(JwtConstants.JWT_KEY_USER_NAME)),
                ObjectUtils.toString(body.get(JwtConstants.JWT_KEY_USER_NO)));
    }

    public static boolean checkAplusInfo(String token,String replace, String publicKey) {
        try {
            Jws<Claims> claimsJws = parserToken(token.replace(replace, ""), publicKey);
            Claims body = claimsJws.getBody();
            return ObjectUtils.toString(body.get(JwtConstants.CLAIM_KEY_USER_KEY)) != null;
        } catch (Exception EX) {
            return false;
        }
    }

    /**
     * 获取token中的用户信息
     *
     * @param token     用户请求中的令牌
     * @param publicKey 公钥
     * @return 用户信息
     * @throws Exception
     */
    public static AuthorizedUserPo getInfoFromToken(String token, byte[] publicKey) throws Exception {
        Jws<Claims> claimsJws = parserToken(token, publicKey);
        Claims body = claimsJws.getBody();
        return new AuthorizedUserPo(
                ObjectUtils.toString(body.get(JwtConstants.JWT_KEY_USER_NAME)),
                ObjectUtils.toString(body.get(JwtConstants.JWT_KEY_USER_NO))
        );
    }
}

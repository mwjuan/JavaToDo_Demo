package com.tododemo.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.tododemo.config.JwtPropertiesConfig;
import com.tododemo.entity.User;
import com.tododemo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Calendar;
import java.util.Map;

@Lazy
@Slf4j
@Configuration
@Component
public class JwtUtil {
    @Autowired
    protected JwtPropertiesConfig jwtPropertiesConfig;
    private static JwtPropertiesConfig jwtpc;

    @PostConstruct
    public void init() {
        jwtpc = jwtPropertiesConfig;
    }

    /**
     * 生成jwtToken
     *
     * @param map 生成token的参数
     * @return 返回token
     */
    public String generateToken(Map<String, String> map) {
        Calendar instance = Calendar.getInstance();
        //设置过期
        instance.add(Calendar.HOUR, jwtPropertiesConfig.expire);
        //创建JWTBuilder
        JWTCreator.Builder builder = JWT.create();
        //Payload配置
        map.forEach(builder::withClaim);
        String token = builder.withExpiresAt(instance.getTime())
                .sign(Algorithm.HMAC256(jwtPropertiesConfig.secret));
        log.info(">>>>>> generateToken: [{}]", token);
        return token;//签名
    }

    /**
     * 验证 token 合法性
     */
    public static String verifyToken(String token) {
        //验证合法性
        JWT.require(Algorithm.HMAC256(jwtpc.secret)).build().verify(token);
        return getTokenInfo(token);
    }

    /**
     * 解析token
     *
     * @param token
     */
    /**
     * 获取token中放入的信息
     */
    private static String getTokenInfo(String token) {
        Map<String, Claim> map = null;
        try {
            Algorithm algorithm = Algorithm.HMAC256(jwtpc.secret);
            JWTVerifier verifier = JWT.require(algorithm)
                    .build();
            DecodedJWT jwt = verifier.verify(token);
            map = jwt.getClaims();
        } catch (JWTVerificationException e) {
            //无效的签名/声明
            System.out.println("验证的token无效");
            e.printStackTrace();
        }

        return String.valueOf(map.get("mobile").asString());
    }
}

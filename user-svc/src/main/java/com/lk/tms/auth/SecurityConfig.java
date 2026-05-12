package com.lk.tms.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lk.tms.common.ApiResponse;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.util.StreamUtils;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.Date;

@Configuration
public class SecurityConfig {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Value("${jwt.public-key-location}")
    private Resource publicKeyLocation;

    @Value("${jwt.private-key-location}")
    private Resource privateKeyLocation;

    @Value("${jwt.expire-minutes:30}")
    private long expireMinutes;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public RSAPublicKey rsaPublicKey() {
        try {
            String pem = StreamUtils.copyToString(publicKeyLocation.getInputStream(), StandardCharsets.UTF_8);
            String content = pem
                    .replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s", "");
            byte[] bytes = Base64.getDecoder().decode(content);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(bytes);
            return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(keySpec);
        } catch (Exception e) {
            throw new IllegalStateException("加载 RSA 公钥失败", e);
        }
    }

    @Bean
    public RSAPrivateKey rsaPrivateKey() {
        try {
            String pem = StreamUtils.copyToString(privateKeyLocation.getInputStream(), StandardCharsets.UTF_8);
            String content = pem
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s", "");
            byte[] bytes = Base64.getDecoder().decode(content);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(bytes);
            return (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(keySpec);
        } catch (Exception e) {
            throw new IllegalStateException("加载 RSA 私钥失败", e);
        }
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity httpSecurity,
            RSAPublicKey publicKey,
            RSAPrivateKey privateKey
    ) {
        httpSecurity
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login").permitAll()
                        .requestMatchers("/v1/user/register", "/v1/order/sync").permitAll()
                        .requestMatchers("/v1/file/downloading").permitAll()
                        .requestMatchers(
                                "/doc.html",
                                "/webjars/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/swagger-resources/**",
                                "/favicon.ico"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new TokenVerifyFilter(publicKey), UsernamePasswordAuthenticationFilter.class)
                .formLogin(form -> form
                        .successHandler((req, rep, auth) -> {
                            Instant now = Instant.now();
                            String token = Jwts.builder()
                                    .issuer("TMS")
                                    .subject(auth.getName())
                                    .issuedAt(Date.from(now))
                                    .notBefore(Date.from(now))
                                    .expiration(Date.from(now.plus(expireMinutes, ChronoUnit.MINUTES)))
                                    .signWith(privateKey)
                                    .compact();

                            rep.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            rep.setCharacterEncoding(StandardCharsets.UTF_8.name());
                            rep.getWriter().write(OBJECT_MAPPER.writeValueAsString(ApiResponse.ok(token)));
                        })
                        .failureHandler((req, rep, ex) -> {
                            rep.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            rep.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            rep.setCharacterEncoding(StandardCharsets.UTF_8.name());
                            rep.getWriter().write(OBJECT_MAPPER.writeValueAsString(ApiResponse.failure("用户名或密码错误")));
                        })
                )
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint((req, rep, ex) -> {
                            rep.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            rep.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            rep.setCharacterEncoding(StandardCharsets.UTF_8.name());
                            rep.getWriter().write(OBJECT_MAPPER.writeValueAsString(ApiResponse.failure("请先登录")));
                        })
                );

        return httpSecurity.build();
    }
}

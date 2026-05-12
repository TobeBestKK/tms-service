package com.lk.tms.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lk.tms.common.ApiResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.interfaces.RSAPublicKey;

public class TokenVerifyFilter extends OncePerRequestFilter {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    private static final String[] WHITE_LIST = {
            "/login",
            "/v1/user/register",
            "/v1/order/sync",
            "/v1/file/downloading",
            "/doc.html",
            "/webjars/**",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/swagger-resources/**",
            "/favicon.ico"
    };

    private final RSAPublicKey publicKey;

    public TokenVerifyFilter(RSAPublicKey publicKey) {
        this.publicKey = publicKey;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        for (String pattern : WHITE_LIST) {
            if (PATH_MATCHER.match(pattern, path)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest req,
            HttpServletResponse rep,
            FilterChain chain
    ) throws ServletException, IOException {

        String token = resolveToken(req);
        if (token == null) {
            chain.doFilter(req, rep);
            return;
        }

        try {
            Claims claims = Jwts.parser()
                    .verifyWith(publicKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            String username = claims.getSubject();
            if (username == null || username.isBlank()) {
                unauthorized(rep, "无效令牌，请重新登录");
                return;
            }

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(username, null, AuthorityUtils.NO_AUTHORITIES);
            SecurityContextHolder.getContext().setAuthentication(authentication);

            chain.doFilter(req, rep);
        } catch (ExpiredJwtException ex) {
            SecurityContextHolder.clearContext();
            unauthorized(rep, "登录已过期，请重新登录");
        } catch (JwtException ex) {
            SecurityContextHolder.clearContext();
            unauthorized(rep, "无效令牌，请重新登录");
        }
    }

    private String resolveToken(HttpServletRequest req) {
        String token = req.getHeader("Token");
        if (token != null && !token.isBlank()) {
            return token.trim();
        }

        String authorization = req.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Bearer ")) {
            return authorization.substring(7).trim();
        }

        return null;
    }

    private void unauthorized(HttpServletResponse rep, String msg) throws IOException {
        rep.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        rep.setContentType(MediaType.APPLICATION_JSON_VALUE);
        rep.setCharacterEncoding(StandardCharsets.UTF_8.name());
        rep.getWriter().write(OBJECT_MAPPER.writeValueAsString(ApiResponse.failure(msg)));
    }
}

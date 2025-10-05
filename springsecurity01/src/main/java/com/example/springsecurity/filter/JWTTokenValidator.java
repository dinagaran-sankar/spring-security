package com.example.springsecurity.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class JWTTokenValidator extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String jwtValidationToken = request.getHeader("JWTToken");
        System.out.println("token jwt: " + jwtValidationToken);
        if (jwtValidationToken!=null)
        {
            Environment environment = getEnvironment();
            try{
                String secret = environment.getProperty("JWT_SECRET_KEY",
                        "and0c2VjcmV0LWtleS1EaW5hdXNlciQxMjM0NQ==");
                SecretKey secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
                if (secretKey!=null)
                {
                    Claims claims = Jwts.parser().verifyWith(secretKey)
                            .build().parseSignedClaims(jwtValidationToken).getPayload();
                    String userName = String.valueOf(claims.get("userName"));
                    String authority = String.valueOf(claims.get("authority"));
                    Authentication authentication = new UsernamePasswordAuthenticationToken(userName,
                            null, AuthorityUtils.commaSeparatedStringToAuthorityList(authority));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (Exception e) {
                throw new BadCredentialsException("Invalid authentication details");
            }
        }
        filterChain.doFilter(request,response);

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return request.getServletPath().equals("/loginUser");
    }
}

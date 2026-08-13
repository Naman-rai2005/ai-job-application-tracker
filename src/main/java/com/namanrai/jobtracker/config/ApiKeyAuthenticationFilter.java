package com.namanrai.jobtracker.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private final String key;

    public ApiKeyAuthenticationFilter(@Value("${app.security.api-key:}") String key) {
        this.key = key;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest req,
            HttpServletResponse res,
            FilterChain chain) throws ServletException, IOException {
        String path = req.getRequestURI();

        if (HttpMethod.GET.matches(req.getMethod())
                || HttpMethod.OPTIONS.matches(req.getMethod())
                || path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")) {
            chain.doFilter(req, res);
            return;
        }

        String supplied = req.getHeader("X-API-KEY");
        if (!key.isBlank() && key.equals(supplied)) {
            var authentication = new UsernamePasswordAuthenticationToken(
                    "api-key-client", null, AuthorityUtils.createAuthorityList("ROLE_API"));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            chain.doFilter(req, res);
            return;
        }

        res.sendError(401, "Valid X-API-KEY header is required for write operations");
    }
}

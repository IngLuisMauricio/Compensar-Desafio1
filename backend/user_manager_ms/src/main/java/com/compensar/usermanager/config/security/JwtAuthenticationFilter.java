package com.compensar.usermanager.config.security;

import com.compensar.usermanager.config.exceptions.AuthSessionError;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Set<String> PUBLIC_EXACT_PATHS = Set.of(
            "/api/auth/login",
            "/actuator/health",
            "/swagger-ui.html",
            "/v3/api-docs",
            "/docs",
            "/openapi");
    private static final List<String> PUBLIC_PATH_PREFIXES = List.of(
            "/swagger-ui/",
            "/v3/api-docs/",
            "/docs/",
            "/openapi/");

    private final JwtService jwt_service;
    private final SessionValidator session_validator;
    private final ObjectMapper object_mapper;

    public JwtAuthenticationFilter(JwtService jwt_service, SessionValidator session_validator, ObjectMapper object_mapper) {
        this.jwt_service = jwt_service;
        this.session_validator = session_validator;
        this.object_mapper = object_mapper;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filter_chain) throws ServletException, IOException {
        String path = request.getRequestURI();
        if (is_public_path(path)) {
            filter_chain.doFilter(request, response);
            return;
        }

        try {
            String auth_header = request.getHeader(HttpHeaders.AUTHORIZATION);
            if (auth_header == null || !auth_header.startsWith("Bearer ")) {
                throw new AuthSessionError("Unauthorized");
            }

            String token = auth_header.substring(7);
            Claims claims = jwt_service.validate_token(token);
            if (!session_validator.is_active_token(token)) {
                throw new AuthSessionError("Unauthorized");
            }

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    claims.getSubject(),
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_USER")));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            filter_chain.doFilter(request, response);
        } catch (RuntimeException error) {
            SecurityContextHolder.clearContext();
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            object_mapper.writeValue(response.getWriter(), Map.of(
                    "message", "Unauthorized",
                    "request_id", request.getHeader("X-Request-ID") == null ? "unknown" : request.getHeader("X-Request-ID"),
                    "date", OffsetDateTime.now().toString()));
        }
    }

    private boolean is_public_path(String path) {
        return PUBLIC_EXACT_PATHS.contains(path) || PUBLIC_PATH_PREFIXES.stream().anyMatch(path::startsWith);
    }
}

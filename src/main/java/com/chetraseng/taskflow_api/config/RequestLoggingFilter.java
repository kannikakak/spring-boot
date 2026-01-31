package com.chetraseng.taskflow_api.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        // 1. Pre-processing (before controller)
        log.info("Incoming request: {} {}", request.getMethod(), request.getRequestURI());

        // 2. Continue filter chain
        filterChain.doFilter(request, response);

        // 3. Post-processing (after controller)
        log.info("Response status: {}", response.getStatus());
    }
}

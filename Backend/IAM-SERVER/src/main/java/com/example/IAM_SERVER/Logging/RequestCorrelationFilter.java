package com.example.IAM_SERVER.infrastructure.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

public class RequestCorrelationFilter extends OncePerRequestFilter {

    private static final String REQUEST_ID = "requestId";
    private static final String HTTP_METHOD = "httpMethod";
    private static final String ENDPOINT = "endpoint";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String requestId = UUID.randomUUID().toString();

        // Preserve any previous MDC values.
        String previousRequestId = MDC.get(REQUEST_ID);
        String previousHttpMethod = MDC.get(HTTP_METHOD);
        String previousEndpoint = MDC.get(ENDPOINT);

        try {
            MDC.put(REQUEST_ID, requestId);
            MDC.put(HTTP_METHOD, request.getMethod());
            MDC.put(ENDPOINT, request.getRequestURI());

            response.setHeader("X-Request-ID", requestId);

            filterChain.doFilter(request, response);

        } finally {
            restoreMdcValue(REQUEST_ID, previousRequestId);
            restoreMdcValue(HTTP_METHOD, previousHttpMethod);
            restoreMdcValue(ENDPOINT, previousEndpoint);
        }
    }

    private void restoreMdcValue(String key, String previousValue) {
        if (previousValue == null) {
            MDC.remove(key);
        } else {
            MDC.put(key, previousValue);
        }
    }
}
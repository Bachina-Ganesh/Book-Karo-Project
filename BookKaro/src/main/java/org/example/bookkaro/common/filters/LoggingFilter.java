package org.example.bookkaro.common.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(1)
public class LoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String uuid = UUID.randomUUID().toString();
        Long startTime = System.currentTimeMillis();

        MDC.put("RequestId", uuid);
        try {
            filterChain.doFilter(request, response);
        }
        catch (Exception e) {
            log.error("Exception occurred while processing request {}", e.getMessage());
        }
        finally {
            Long endTime = System.currentTimeMillis();
            MDC.clear();
            response.setHeader("RequestId", uuid);
            log.info("Request : {}, takes time: {},", request.getRequestURI(), endTime - startTime);
        }
    }
}

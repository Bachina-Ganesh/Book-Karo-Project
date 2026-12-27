package org.example.bookkaro.common.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(2)
public class AdminFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String requestURI = request.getRequestURI();
        String header = request.getHeader("X-Admin-Key");

        if(!requestURI.contains("/admin")) {
            response.setStatus(401);
            response.setContentType("application/json");
            response.getWriter().write("""
                    {
                    "message": "Only Admins can access"
                    }""");
        }
        else if(!"Book-Karo".equals(header)) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("""
                    {
                    "message": "Admin-Key Must be an valid one"
                    }
                    """);
        }
        else {
            filterChain.doFilter(request, response);
        }
    }
}

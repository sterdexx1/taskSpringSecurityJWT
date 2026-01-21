package com.project.taskSpringSecurityJWT.configuration;

import com.project.taskSpringSecurityJWT.enums.AuthLogEnum;
import com.project.taskSpringSecurityJWT.service.AuthLogService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@AllArgsConstructor
public class LoggingFilter extends OncePerRequestFilter {

    private final AuthLogService authLogService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        authLogService.logEvent(
                username,
                AuthLogEnum.REQUEST_RECEIVED,
                "URI: " + request.getRequestURI() + ", Method: " + request.getMethod()
        );

        filterChain.doFilter(request, response);

    }
}

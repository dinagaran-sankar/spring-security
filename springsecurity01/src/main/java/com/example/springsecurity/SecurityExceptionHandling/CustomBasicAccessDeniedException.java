package com.example.springsecurity.SecurityExceptionHandling;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;
import java.time.LocalDateTime;

public class CustomBasicAccessDeniedException implements AccessDeniedHandler {
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException, ServletException {
        LocalDateTime localDateTime = LocalDateTime.now();
        String path = request.getRequestURI();
        String message = (accessDeniedException!=null&&accessDeniedException.getMessage()!=null)? accessDeniedException.getMessage() : "Authorization Not found";
        response.setHeader("Spring Security Practice " , "Authorization Not found");
        //response.sendError(HttpStatus.FORBIDDEN.value(), HttpStatus.FORBIDDEN.getReasonPhrase());
        response.setStatus(HttpStatus.FORBIDDEN.value());
        String jsonResponse = String.format(("{\"timestamp\": \"%s\", \"status\": %d, \"error\": \"%s\", " +
                        "\"message\": \"%s\", \"path\": \"%s\"}")
                ,localDateTime,HttpStatus.FORBIDDEN.value(), HttpStatus.FORBIDDEN.getReasonPhrase()
                ,message,path);
        response.getWriter().write(jsonResponse);

    }
}

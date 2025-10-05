//package com.example.springsecurity.filter;
//
//import jakarta.servlet.*;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.http.HttpHeaders;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.util.StringUtils;
//
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.util.Base64;
//
//public class RequestValidationFilterBefore implements Filter {
//
//    @Override
//    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
//                         FilterChain filterChain) throws IOException, ServletException {
//
//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        HttpServletResponse response = (HttpServletResponse) servletResponse;
//        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
//        if (header!=null)
//        {
//            header=header.trim();
//            if(StringUtils.startsWithIgnoreCase(header,"Basic "))
//            {
//                byte[] bytes = header.substring(6).getBytes(StandardCharsets.UTF_8);
//                byte[] decode;
//                try{
//                  decode = Base64.getDecoder().decode(bytes);
//                  String token = new String(decode,StandardCharsets.UTF_8);
//                   int delim =  token.indexOf(":");
//                  if (delim==-1)
//                  {
//                      throw new BadCredentialsException("Invalid basic authentication filter");
//                  }
//                    String userName = token.substring(0, delim);
//                  if (userName.toLowerCase().contains("dina35"))
//                  {
//                      response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//                      return;
//                  }
//                }
//                catch (IllegalArgumentException e)
//                {
//                    throw new BadCredentialsException("basic authentication decode failed");
//                }
//            }
//        }
//        filterChain.doFilter(request,response);
//    }
//}

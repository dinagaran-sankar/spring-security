//package com.example.springsecurity.SecurityConfig;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Profile;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//@Profile("prod")
//@RequiredArgsConstructor
//public class CustomizeProdUsernamePasswordAuthenticationProvider implements AuthenticationProvider {
//
////    private final UserDetailsService userDetailsService;
////    private final PasswordEncoder passwordEncoder;
////
////    @Override
////    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
////
////        String name = authentication.getName();
////        String credentials = authentication.getCredentials().toString();
////        UserDetails userDetails = userDetailsService.loadUserByUsername(name);
////        if (passwordEncoder.matches(credentials, userDetails.getPassword()))
////        {
////            return new UsernamePasswordAuthenticationToken(name,credentials,userDetails.getAuthorities());
////        }
////        else {
////            throw new BadCredentialsException("User details not found ");
////        }
////    }
////
////    @Override
////    public boolean supports(Class<?> authentication) {
////       return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
////    }
//}

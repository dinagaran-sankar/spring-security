package com.example.springsecurity.SecurityConfig;

import com.example.springsecurity.SecurityExceptionHandling.CustomBasicAccessDeniedException;
import com.example.springsecurity.SecurityExceptionHandling.CustomBasicAuthenticationEntryPoint;
import com.example.springsecurity.filter.CsrfCustomConfigFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.password.HaveIBeenPwnedRestApiPasswordChecker;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.web.util.matcher.AnyRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Collections;

@Configuration
@Profile("prod")
public class BankProdSecurityConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {


        http.securityContext(securityConfig->securityConfig.requireExplicitSave(false));
        http.csrf(config->config.csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler())
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse()))
                        .addFilterAfter(new CsrfCustomConfigFilter(), BasicAuthenticationFilter.class);
        http.cors(config-> config.configurationSource(new CorsConfigurationSource() {
            @Override
            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                 CorsConfiguration configuration = new CorsConfiguration();
                 configuration.setAllowedOrigins(Collections.singletonList("some url"));
                 configuration.setAllowCredentials(true);
                 configuration.setAllowedMethods(Collections.singletonList("*"));
                 configuration.setAllowedHeaders(Collections.singletonList("*"));
                 configuration.setMaxAge(3600L);
                return configuration;
            }
        }));


        http.sessionManagement(smc->smc.invalidSessionUrl("/invalidSession")
                        .sessionCreationPolicy(SessionCreationPolicy.ALWAYS)
                        .maximumSessions(3)
                        .maxSessionsPreventsLogin(true))//.expiredUrl()
                .redirectToHttps((https)->
                        https.requestMatchers(AnyRequestMatcher.INSTANCE));
        //http.csrf(csfr->csfr.disable());
        //refer springbootwebsecurityclass
        //http.authorizeHttpRequests((requests) -> ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)requests.anyRequest()).authenticated());
        http.authorizeHttpRequests((requests) ->
                requests.requestMatchers("/account","cards","/loans","/login").authenticated()
                        .requestMatchers("/contact","/error","/registerUser","/invalidSession").permitAll());
       http.formLogin(Customizer.withDefaults());
       // http.formLogin(flc->flc.disable());
        //http.httpBasic(Customizer.withDefaults());
        http.httpBasic(aep->aep.authenticationEntryPoint(new CustomBasicAuthenticationEntryPoint()));
        http.exceptionHandling(adp->adp.accessDeniedHandler(new CustomBasicAccessDeniedException()));
        http.exceptionHandling(adp->adp.accessDeniedPage("/deniedpage"));//login page only not rest
        //http.exceptionHandling(arp->arp.authenticationEntryPoint(new CustomBasicAuthenticationEntryPoint()));
        //http.httpBasic(hlc->hlc.disable());
        return (SecurityFilterChain)http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    /**
     * From Spring Security 6.3 version
     * @return
     */
    @Bean
    public CompromisedPasswordChecker compromisedPasswordChecker() {
        return new HaveIBeenPwnedRestApiPasswordChecker();
    }
}

package com.example.springsecurity.SecurityConfig;

import com.example.springsecurity.OAuth2.KeyCloakOauth2Converter;
import com.example.springsecurity.SecurityExceptionHandling.CustomBasicAccessDeniedException;
import com.example.springsecurity.filter.CsrfCustomConfigFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.password.HaveIBeenPwnedRestApiPasswordChecker;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Arrays;
import java.util.Collections;

@Configuration
@Profile("!prod")
public class BankSecurityConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeyCloakOauth2Converter());
        //http.securityContext(securityConfig-> securityConfig.requireExplicitSave(false));
        http.csrf(config-> config.csrfTokenRequestHandler(
                new CsrfTokenRequestAttributeHandler())
                        .ignoringRequestMatchers("/account")
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse()))
                .addFilterAfter(new CsrfCustomConfigFilter(), BasicAuthenticationFilter.class);
                //addFilterBefore(new RequestValidationFilterBefore(),BasicAuthenticationFilter.class)
                       // .addFilterBefore(new JWTTokenValidator(), BasicAuthenticationFilter.class)
                               // .addFilterAfter(new JWTTokenGenerator(), BasicAuthenticationFilter.class);
        http.cors(config-> config.configurationSource(
                new CorsConfigurationSource() {
            @Override
            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                CorsConfiguration configuration = new CorsConfiguration();
                configuration.setAllowedOrigins(Collections.singletonList("some url"));
                configuration.setAllowCredentials(true);
                configuration.setAllowedMethods(Collections.singletonList("*"));
                configuration.setAllowedHeaders(Collections.singletonList("*"));
                configuration.setExposedHeaders(Arrays.asList("JWTToken"));
                configuration.setMaxAge(3600L);//1 hour
                return configuration;
            }
        }));
        http.sessionManagement(smc->
                        smc.invalidSessionUrl("/invalidSession")
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                        .maximumSessions(1).maxSessionsPreventsLogin(true))
                //.csrf(csfr->csfr.disable())
        //refer springbootwebsecurityclass
        //http.authorizeHttpRequests((requests) -> ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)requests.anyRequest()).authenticated());
        .authorizeHttpRequests((requests) ->
                requests
                        .requestMatchers("/account").hasRole("USER")
                        //.requestMatchers("/login").hasRole("USER")
                        .requestMatchers("/registerUser").hasAnyRole("USER","ADMIN")//multiplr authority
//                       .requestMatchers("/registerUser").hasAnyAuthority("RegisterCustomer")//multiplr authority
//                        .requestMatchers("/account").hasAuthority("VIEWACCOUNT")
//                        .requestMatchers("/registerUser").hasAnyAuthority("RegisterCustomer")//multiplr authority
                        .requestMatchers("cards","/loans","/loginUser").authenticated()
                        .requestMatchers("/contact","/error","/invalidSession").permitAll());

        http.oauth2ResourceServer(rsc->rsc.jwt(
                jwtConfigurer -> jwtConfigurer.
                        jwtAuthenticationConverter(jwtAuthenticationConverter)));
       //http.formLogin(Customizer.withDefaults());
       // http.formLogin(flc->flc.disable());
        //http.httpBasic(Customizer.withDefaults());
        //http.httpBasic(aep->aep.authenticationEntryPoint(new CustomBasicAuthenticationEntryPoint()));
        http.exceptionHandling(adp->adp.accessDeniedHandler(new CustomBasicAccessDeniedException()));
        //shttp.exceptionHandling(adp->adp.accessDeniedPage("/deniedpage"));//login page only not rest
       // http.exceptionHandling(aep->aep.authenticationEntryPoint(new CustomBasicAuthenticationEntryPoint()));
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

//    @Bean
//    public static GrantedAuthorityDefaults grantedAuthority()
//    {
//        return new GrantedAuthorityDefaults("ACTION_");
//    }
}

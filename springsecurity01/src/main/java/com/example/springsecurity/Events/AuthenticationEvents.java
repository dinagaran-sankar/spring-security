package com.example.springsecurity.Events;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AuthenticationEvents {

    @EventListener
    public void onSuccess(AuthenticationSuccessEvent authenticationEvents)
    {
        log.info("Login authentication sucess: " + authenticationEvents.getAuthentication().getName());
    }

    @EventListener
    public void onfailure(AbstractAuthenticationFailureEvent abstractAuthenticationFailureEvent)
    {
        log.error("logon authentication failed: " + abstractAuthenticationFailureEvent.getAuthentication().getName(),
                abstractAuthenticationFailureEvent.getException().getMessage());
    }
}

package com.example.springsecurity.Events;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authorization.event.AuthorizationDeniedEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AuthorizationEvents {

    @EventListener
    public void onfailure(AuthorizationDeniedEvent authorizationDeniedEvent)
    {
        log.error(" authorization failed due to role has not specified :"
                        + authorizationDeniedEvent.getAuthentication().get().getName()
             + authorizationDeniedEvent.getAuthorizationDecision().toString());
    }
}

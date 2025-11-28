package io.reflectoring.demo.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

//@Slf4j
@Component
public class AuthenticationEvents {

    Logger log = LoggerFactory.getLogger(AuthenticationEvents.class);
    @EventListener
    public void onSuccess(AuthenticationSuccessEvent successEvent) {
        log.info("User has been logged in with name: {}", successEvent.getAuthentication().getName());
    }

    @EventListener
    public void onFailure(AbstractAuthenticationFailureEvent failureEvent) {
        log.error("User not logged in for name {}, because {}", failureEvent.getAuthentication().getName(), failureEvent.getException().getMessage());
    }
}

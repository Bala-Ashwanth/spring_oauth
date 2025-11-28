package io.reflectoring.demo.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.security.authorization.event.AuthorizationDeniedEvent;
import org.springframework.stereotype.Component;

@Component
public class AuthorizationEvents {

    Logger log = LoggerFactory.getLogger(AuthorizationEvents.class);


    @EventListener
    public void onFailure(AuthorizationDeniedEvent failureEvent) {
        log.error("User not logged in for name {}, because {}", failureEvent.getAuthentication().get().getName(), failureEvent.getAuthorizationResult().toString());
    }

}

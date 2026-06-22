package com.codingshuttle.anuj.prod_ready_features.prod_ready_features.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        // currently returning a hardcoded value, in a real application this should return the currently authenticated user.
        // the steps are:
        // get security context
        //get authentication
        // get the principal
        // get the username from the principal
        return Optional.of("Ishaan Gupta");
    }
}

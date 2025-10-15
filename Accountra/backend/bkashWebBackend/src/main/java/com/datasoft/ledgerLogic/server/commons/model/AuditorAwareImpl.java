package com.datasoft.ledgerLogic.server.commons.model;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("Masum");
    }

//    @Override
//    public String getCurrentAuditor() {
//        return "Naresh";
//        // Can use Spring Security to return currently logged in user
//        // return ((User) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername()
//    }
}
package com.example.GestiondeProjetsAgile.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
@Slf4j
public class AuditAspect {

    @AfterReturning("execution(* com.example.GestiondeProjetsAgile.service.impl.ProductBacklogServiceImpl.delete(..)) && args(id)")
    public void logSuppression(Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String utilisateur = (auth != null) ? auth.getName() : "inconnu";

        log.info("Backlog id={} supprimé par '{}'", id, utilisateur);
    }
}
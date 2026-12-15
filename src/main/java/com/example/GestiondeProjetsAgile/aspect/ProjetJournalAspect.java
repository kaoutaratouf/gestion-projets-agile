package com.example.GestiondeProjetsAgile.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.Arrays;

/** Journalise les modifications et suppressions faites par ProjetService. */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class ProjetJournalAspect {

    private final HttpServletRequest request;

    @Around("execution(* com.example.GestiondeProjetsAgile.service.ProjetService*.modifier*(..)) || "
            + "execution(* com.example.GestiondeProjetsAgile.service.ProjetService*.update*(..)) || "
            + "execution(* com.example.GestiondeProjetsAgile.service.ProjetService*.supprimer*(..))")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {
        String action = pjp.getSignature().getName();
        String donnees = Arrays.toString(pjp.getArgs());
        Principal principal = request.getUserPrincipal();
        String qui = principal == null ? "anonyme" : principal.getName();

        try {
            Object resultat = pjp.proceed();
            log.info("[PROJET] {} par {} : {} -> SUCCES", action, qui, donnees);
            return resultat;
        } catch (Throwable e) {
            log.warn("[PROJET] {} par {} : {} -> ECHEC ({})", action, qui, donnees, e.getMessage());
            throw e;
        }
    }
    @org.aspectj.lang.annotation.Before(
            "within(com.example.GestiondeProjetsAgile.controller..*) || "
                    + "within(com.example.GestiondeProjetsAgile.service..*)")
    public void test(org.aspectj.lang.JoinPoint jp) {
        log.info("[TEST AOP] {}", jp.getSignature().toShortString());
    }
}

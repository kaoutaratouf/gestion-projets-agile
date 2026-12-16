
package com.example.GestiondeProjetsAgile.aspect;

import com.example.GestiondeProjetsAgile.annotation.Journalise;
import com.example.GestiondeProjetsAgile.entity.enums.StatutJournal;
import com.example.GestiondeProjetsAgile.service.JournalProjetService;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.support.AopUtils;
import org.springframework.context.expression.MethodBasedEvaluationContext;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.Ordered;
import org.springframework.core.ParameterNameDiscoverer;
import org.springframework.core.annotation.Order;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class JournalAspect {

    private static final Logger log =
            LoggerFactory.getLogger(JournalAspect.class);

    private final JournalProjetService journalService;

    private final SpelExpressionParser parser =
            new SpelExpressionParser();

    private final ParameterNameDiscoverer nameDiscoverer =
            new DefaultParameterNameDiscoverer();

    public JournalAspect(JournalProjetService journalService) {
        this.journalService = journalService;
    }

    @Around("@annotation(com.example.GestiondeProjetsAgile.annotation.Journalise)")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {

        Method method =
                ((MethodSignature) pjp.getSignature()).getMethod();

        Method specific = AopUtils.getMostSpecificMethod(
                method, pjp.getTarget().getClass());

        Journalise journalise = specific.getAnnotation(Journalise.class);

        if (journalise == null) {
            journalise = method.getAnnotation(Journalise.class);
        }

        log.info("1. JOURNAL ASPECT START");

        Object result;

        try {
            result = pjp.proceed();
            log.info("2. BUSINESS METHOD SUCCESS");

        } catch (Throwable ex) {
            log.error("2. BUSINESS METHOD FAILED", ex);

            enregistrer(pjp, specific, journalise, null,
                    StatutJournal.ECHEC, ex);

            throw ex;
        }

        log.info("3. SAVING JOURNAL");

        enregistrer(pjp, specific, journalise, result,
                StatutJournal.SUCCES, null);

        log.info("4. JOURNAL PROCESS FINISHED");

        return result;
    }

    private void enregistrer(
            ProceedingJoinPoint pjp,
            Method method,
            Journalise journalise,
            Object result,
            StatutJournal statut,
            Throwable erreur) {

        try {
            EvaluationContext context =
                    new MethodBasedEvaluationContext(
                            pjp.getTarget(),
                            method,
                            pjp.getArgs(),
                            nameDiscoverer
                    );

            context.setVariable("result", result);

            Long projetId = evaluer(
                    journalise.projetId(), context, Long.class);

            Long entiteId = evaluer(
                    journalise.entiteId(), context, Long.class);

            String details = evaluer(
                    journalise.details(), context, String.class);

            if (erreur != null) {
                String message = erreur.getClass().getSimpleName()
                        + ": " + erreur.getMessage();

                details = details == null
                        ? message
                        : details + " | " + message;
            }

            journalService.enregistrer(
                    journalise.action(),
                    journalise.entite(),
                    projetId,
                    entiteId,
                    statut,
                    details
            );

        } catch (Exception e) {
            log.error("Journal: could not write the line for {}",
                    pjp.getSignature(), e);
        }
    }

    private <T> T evaluer(
            String expression,
            EvaluationContext context,
            Class<T> type) {

        if (expression == null || expression.isBlank()) {
            return null;
        }

        try {
            return parser.parseExpression(expression)
                    .getValue(context, type);
        } catch (Exception e) {
            log.warn("Journal SpEL evaluation failed: {}", expression, e);
            return null;
        }
    }
}

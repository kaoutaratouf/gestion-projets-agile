package com.example.GestiondeProjetsAgile.annotation;

import com.example.GestiondeProjetsAgile.entity.enums.ActionJournal;
import com.example.GestiondeProjetsAgile.entity.enums.TypeEntite;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a service method whose execution must be written in the project journal.
 *
 * projetId, entiteId and details are SpEL expressions evaluated on the method:
 *   #nomDuParametre   -> a parameter of the method
 *   #result           -> the returned value (only on success)
 * Examples: "#projetId", "#result.id()", "'role=' + #request.role()"
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Journalise {

    ActionJournal action();

    TypeEntite entite();

    /** Id of the project concerned (SpEL). */
    String projetId() default "";

    /** Id of the entity concerned (SpEL). */
    String entiteId() default "";

    /** Free text to store (SpEL). */
    String details() default "";
}

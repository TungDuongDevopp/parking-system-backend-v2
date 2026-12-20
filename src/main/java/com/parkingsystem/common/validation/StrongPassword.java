package com.parkingsystem.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StrongPasswordValidator.class)
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface StrongPassword {

    String message() default "The password must be at least 8 characters long and include lowercase letters, uppercase letters, numbers, and special characters.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

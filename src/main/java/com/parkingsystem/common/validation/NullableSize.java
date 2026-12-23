package com.parkingsystem.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NullableSizeValidator.class)
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface NullableSize {

    int min() default 0;

    int max() default Integer.MAX_VALUE;

    String message() default "Field length is out of range";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

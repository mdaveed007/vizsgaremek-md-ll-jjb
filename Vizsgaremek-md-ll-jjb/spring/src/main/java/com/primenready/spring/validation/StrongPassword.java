package com.primenready.spring.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = StrongPasswordValidator.class)
public @interface StrongPassword {

    int minLength();

    String message() default "A jelszó nem elég erős vagy túl rövid: minimum 8 karakter hosszú legyen, tartalmaznia kell betűt, számot, és speciális karaktert";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}

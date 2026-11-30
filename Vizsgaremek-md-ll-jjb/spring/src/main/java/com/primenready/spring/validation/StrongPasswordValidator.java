package com.primenready.spring.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    private int minLength;

    @Override
    public void initialize(StrongPassword annotation) {
        this.minLength = annotation.minLength();
    }

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null) {
            return true;
        }

        boolean isLetter = false;
        boolean isNum = false;
        boolean isSpec = false;

        for (char c : password.toCharArray()) {
            if (Character.isLetter(c)) {
                isLetter = true;
            }
            else if (Character.isDigit(c)) {
                isNum = true;
            }
            else if (!Character.isWhitespace(c)) {
                isSpec = true;
            }
        }

        boolean acceptable = password.length() >= minLength;
        return acceptable && isLetter && isNum && isSpec;
    }

}

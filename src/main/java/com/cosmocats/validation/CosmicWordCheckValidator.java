package com.cosmocats.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class CosmicWordCheckValidator implements ConstraintValidator<CosmicWordCheck, String> {

    private static final List<String> COSMIC_TERMS = List.of("star", "galaxy", "comet", "planet", "moon", "nebula", "space", "cosmo");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;
        String lowerValue = value.toLowerCase();
        return COSMIC_TERMS.stream().anyMatch(lowerValue::contains);
    }
}
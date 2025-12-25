package com.cosmocats.service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeatureToggleService {

    private final Environment environment;

    public boolean isFeatureEnabled(String featureName) {
        // Ищем в конфиге ключ: feature.toggles.ИМЯ
        String propertyKey = "feature.toggles." + featureName;
        return Boolean.TRUE.equals(environment.getProperty(propertyKey, Boolean.class));
    }
}
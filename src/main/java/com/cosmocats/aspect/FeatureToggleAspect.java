package com.cosmocats.aspect;

import com.cosmocats.annotation.FeatureToggle;
import com.cosmocats.exception.FeatureNotAvailableException;
import com.cosmocats.service.FeatureToggleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class FeatureToggleAspect {

    private final FeatureToggleService featureToggleService;

    @Around("@annotation(featureToggle)")
    public Object checkFeatureToggle(ProceedingJoinPoint joinPoint, FeatureToggle featureToggle) throws Throwable {
        String featureName = featureToggle.value();

        if (featureToggleService.isFeatureEnabled(featureName)) {
            // Если включено — пропускаем выполнение дальше
            return joinPoint.proceed();
        } else {
            // Если выключено — блокируем и кидаем ошибку
            log.warn("Feature {} is disabled. Blocking execution.", featureName);
            throw new FeatureNotAvailableException(featureName);
        }
    }
}
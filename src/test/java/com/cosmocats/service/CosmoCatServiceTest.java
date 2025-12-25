package com.cosmocats.service;

import com.cosmocats.exception.FeatureNotAvailableException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
// Принудительно задаем настройки для теста
@TestPropertySource(properties = {
        "feature.toggles.cosmoCats=true",
        "feature.toggles.kittyProducts=false"
})
class CosmoCatServiceTest {

    @Autowired
    private CosmoCatService cosmoCatService;

    @Test
    void shouldReturnCats_WhenFeatureEnabled() {
        // Ожидаем, что сработает без ошибок
        assertDoesNotThrow(() -> cosmoCatService.getCosmoCats());
        assertFalse(cosmoCatService.getCosmoCats().isEmpty());
    }

    @Test
    void shouldThrowException_WhenFeatureDisabled() {
        // Ожидаем ошибку FeatureNotAvailableException
        assertThrows(FeatureNotAvailableException.class, () -> {
            cosmoCatService.getSecretFormula();
        });
    }
}
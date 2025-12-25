package com.cosmocats.service;

import com.cosmocats.annotation.FeatureToggle;
import com.cosmocats.domain.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CosmoCatService {

    @FeatureToggle("cosmoCats") // Должно работать (в конфиге true)
    public List<Product> getCosmoCats() {
        return List.of(
                new Product(1L, "Captain Whiskers", 999.99, "CAT"),
                new Product(2L, "Major Tom", 888.88, "CAT")
        );
    }

    @FeatureToggle("kittyProducts") // Должно падать с ошибкой (в конфиге false)
    public String getSecretFormula() {
        return "Secret Catnip Formula";
    }
}
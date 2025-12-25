package com.cosmocats.service;

import com.cosmocats.domain.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final Map<Long, Product> repository = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Product save(Product product) {
        product.setId(idGenerator.getAndIncrement());
        repository.put(product.getId(), product);
        return product;
    }

    public Product getById(Long id) {
        return repository.get(id);
    }

    public List<Product> getAll() {
        return new ArrayList<>(repository.values());
    }

    public void delete(Long id) {
        repository.remove(id);
    }
}
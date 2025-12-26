package com.cosmocats.repository;

import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Кастомний запит з проекцією (Бонус)
    @Query("SELECT p.name as name, p.price as price, c.name as categoryName " +
            "FROM Product p JOIN p.category c " +
            "WHERE p.price > :minPrice ORDER BY p.price DESC")
    List<ProductReport> findExpensiveProducts(Double minPrice);
}
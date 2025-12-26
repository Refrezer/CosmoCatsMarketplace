package com.cosmocats.repository;

import com.cosmocats.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Тут поки що пуссто, Spring сам згенерує методи
}
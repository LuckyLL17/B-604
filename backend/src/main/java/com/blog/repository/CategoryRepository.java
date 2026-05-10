package com.blog.repository;

import com.blog.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    Optional<Category> findByName(String name);
    
    @Query("SELECT c, COUNT(a) FROM Category c LEFT JOIN Article a ON a.category.id = c.id AND a.published = true GROUP BY c")
    List<Object[]> findAllWithArticleCount();
}

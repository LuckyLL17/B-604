package com.blog.repository;

import com.blog.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    
    Page<Article> findByPublishedTrueOrderByCreatedAtDesc(Pageable pageable);
    
    Page<Article> findByCategoryIdAndPublishedTrueOrderByCreatedAtDesc(Long categoryId, Pageable pageable);
    
    @Query("SELECT a FROM Article a WHERE a.published = true AND (a.title LIKE %:keyword% OR a.content LIKE %:keyword%) ORDER BY a.createdAt DESC")
    Page<Article> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    List<Article> findTop5ByPublishedTrueOrderByViewCountDesc();
    
    List<Article> findTop5ByPublishedTrueOrderByCreatedAtDesc();
    
    @Modifying
    @Query("UPDATE Article a SET a.viewCount = a.viewCount + 1 WHERE a.id = :id")
    void incrementViewCount(@Param("id") Long id);
    
    @Query("SELECT COUNT(a) FROM Article a WHERE a.published = true")
    Long countPublishedArticles();
}

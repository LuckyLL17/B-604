package com.blog.repository;

import com.blog.entity.ArticleTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleTagRepository extends JpaRepository<ArticleTag, Long> {
    
    List<ArticleTag> findByArticleId(Long articleId);
    
    void deleteByArticleId(Long articleId);
    
    @Query("SELECT at.articleId FROM ArticleTag at WHERE at.tagId = :tagId")
    List<Long> findArticleIdsByTagId(@Param("tagId") Long tagId);
}

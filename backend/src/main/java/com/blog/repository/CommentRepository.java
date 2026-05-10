package com.blog.repository;

import com.blog.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    
    List<Comment> findByArticleIdAndApprovedTrueOrderByCreatedAtDesc(Long articleId);
    
    Page<Comment> findByArticleIdAndApprovedTrueOrderByCreatedAtDesc(Long articleId, Pageable pageable);
    
    @Query("SELECT COUNT(c) FROM Comment c WHERE c.article.id = :articleId AND c.approved = true")
    Long countByArticleId(@Param("articleId") Long articleId);
    
    Long countByApprovedTrue();
}

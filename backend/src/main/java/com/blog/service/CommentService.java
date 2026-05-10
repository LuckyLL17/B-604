package com.blog.service;

import com.blog.dto.CommentDTO;
import com.blog.dto.PageDTO;
import com.blog.entity.Article;
import com.blog.entity.Comment;
import com.blog.repository.ArticleRepository;
import com.blog.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {
    
    private final CommentRepository commentRepository;
    private final ArticleRepository articleRepository;
    
    public List<CommentDTO> getCommentsByArticleId(Long articleId) {
        return commentRepository.findByArticleIdAndApprovedTrueOrderByCreatedAtDesc(articleId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PageDTO<CommentDTO> getCommentsByArticleIdPaged(Long articleId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Comment> commentPage = commentRepository.findByArticleIdAndApprovedTrueOrderByCreatedAtDesc(articleId, pageable);
        
        List<CommentDTO> dtos = commentPage.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return new PageDTO<>(dtos, commentPage.getNumber(), commentPage.getSize(),
                commentPage.getTotalElements(), commentPage.getTotalPages());
    }
    
    @Transactional
    public CommentDTO createComment(CommentDTO dto) {
        Article article = articleRepository.findById(dto.getArticleId())
                .orElseThrow(() -> new RuntimeException("文章不存在"));
        
        Comment comment = new Comment();
        comment.setNickname(dto.getNickname());
        comment.setEmail(dto.getEmail());
        comment.setContent(dto.getContent());
        comment.setArticle(article);
        comment.setParentId(dto.getParentId());
        comment.setApproved(true);
        
        Comment saved = commentRepository.save(comment);
        return convertToDTO(saved);
    }
    
    @Transactional
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
    
    private CommentDTO convertToDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setNickname(comment.getNickname());
        dto.setEmail(comment.getEmail());
        dto.setContent(comment.getContent());
        dto.setArticleId(comment.getArticle().getId());
        dto.setParentId(comment.getParentId());
        dto.setApproved(comment.getApproved());
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}

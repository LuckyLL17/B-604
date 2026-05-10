package com.blog.service;

import com.blog.dto.*;
import com.blog.entity.Article;
import com.blog.entity.ArticleTag;
import com.blog.entity.Category;
import com.blog.entity.Tag;
import com.blog.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArticleService {
    
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final ArticleTagRepository articleTagRepository;
    private final CommentRepository commentRepository;
    
    public PageDTO<ArticleDTO> getArticles(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Article> articlePage = articleRepository.findByPublishedTrueOrderByCreatedAtDesc(pageable);
        return convertToPageDTO(articlePage);
    }
    
    public PageDTO<ArticleDTO> getArticlesByCategory(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Article> articlePage = articleRepository.findByCategoryIdAndPublishedTrueOrderByCreatedAtDesc(categoryId, pageable);
        return convertToPageDTO(articlePage);
    }
    
    public PageDTO<ArticleDTO> searchArticles(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Article> articlePage = articleRepository.searchByKeyword(keyword, pageable);
        return convertToPageDTO(articlePage);
    }
    
    public PageDTO<ArticleDTO> getArticlesByTag(Long tagId, int page, int size) {
        List<Long> articleIds = articleTagRepository.findArticleIdsByTagId(tagId);
        if (articleIds.isEmpty()) {
            return new PageDTO<>(new ArrayList<>(), page, size, 0, 0);
        }
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Article> articlePage = articleRepository.findByPublishedTrueOrderByCreatedAtDesc(pageable);
        
        List<ArticleDTO> filteredArticles = articlePage.getContent().stream()
                .filter(a -> articleIds.contains(a.getId()))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return new PageDTO<>(filteredArticles, page, size, filteredArticles.size(), 
                (int) Math.ceil((double) filteredArticles.size() / size));
    }
    
    @Transactional
    public ArticleDTO getArticleById(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
        articleRepository.incrementViewCount(id);
        article.setViewCount(article.getViewCount() + 1);
        return convertToDTO(article);
    }
    
    public List<ArticleDTO> getHotArticles() {
        return articleRepository.findTop5ByPublishedTrueOrderByViewCountDesc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ArticleDTO> getRecentArticles() {
        return articleRepository.findTop5ByPublishedTrueOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public ArticleDTO createArticle(ArticleCreateDTO dto) {
        Article article = new Article();
        article.setTitle(dto.getTitle());
        article.setSummary(dto.getSummary());
        article.setContent(dto.getContent());
        article.setCoverImage(dto.getCoverImage());
        article.setPublished(dto.getPublished());
        
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("分类不存在"));
            article.setCategory(category);
        }
        
        Article saved = articleRepository.save(article);
        
        if (dto.getTagIds() != null && !dto.getTagIds().isEmpty()) {
            for (Long tagId : dto.getTagIds()) {
                ArticleTag at = new ArticleTag();
                at.setArticleId(saved.getId());
                at.setTagId(tagId);
                articleTagRepository.save(at);
            }
        }
        
        return convertToDTO(saved);
    }
    
    @Transactional
    public ArticleDTO updateArticle(Long id, ArticleCreateDTO dto) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
        
        article.setTitle(dto.getTitle());
        article.setSummary(dto.getSummary());
        article.setContent(dto.getContent());
        article.setCoverImage(dto.getCoverImage());
        article.setPublished(dto.getPublished());
        
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("分类不存在"));
            article.setCategory(category);
        } else {
            article.setCategory(null);
        }
        
        Article saved = articleRepository.save(article);
        
        articleTagRepository.deleteByArticleId(id);
        if (dto.getTagIds() != null && !dto.getTagIds().isEmpty()) {
            for (Long tagId : dto.getTagIds()) {
                ArticleTag at = new ArticleTag();
                at.setArticleId(saved.getId());
                at.setTagId(tagId);
                articleTagRepository.save(at);
            }
        }
        
        return convertToDTO(saved);
    }
    
    @Transactional
    public void deleteArticle(Long id) {
        articleTagRepository.deleteByArticleId(id);
        articleRepository.deleteById(id);
    }
    
    private PageDTO<ArticleDTO> convertToPageDTO(Page<Article> page) {
        List<ArticleDTO> dtos = page.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new PageDTO<>(dtos, page.getNumber(), page.getSize(), 
                page.getTotalElements(), page.getTotalPages());
    }
    
    private ArticleDTO convertToDTO(Article article) {
        ArticleDTO dto = new ArticleDTO();
        dto.setId(article.getId());
        dto.setTitle(article.getTitle());
        dto.setSummary(article.getSummary());
        dto.setContent(article.getContent());
        dto.setCoverImage(article.getCoverImage());
        dto.setViewCount(article.getViewCount());
        dto.setPublished(article.getPublished());
        dto.setCreatedAt(article.getCreatedAt());
        dto.setUpdatedAt(article.getUpdatedAt());
        
        if (article.getCategory() != null) {
            dto.setCategoryId(article.getCategory().getId());
            dto.setCategoryName(article.getCategory().getName());
        }
        
        List<ArticleTag> articleTags = articleTagRepository.findByArticleId(article.getId());
        List<TagDTO> tags = articleTags.stream()
                .map(at -> tagRepository.findById(at.getTagId()).orElse(null))
                .filter(t -> t != null)
                .map(t -> {
                    TagDTO tagDTO = new TagDTO();
                    tagDTO.setId(t.getId());
                    tagDTO.setName(t.getName());
                    tagDTO.setColor(t.getColor());
                    return tagDTO;
                })
                .collect(Collectors.toList());
        dto.setTags(tags);
        
        Long commentCount = commentRepository.countByArticleId(article.getId());
        dto.setCommentCount(commentCount);
        
        return dto;
    }
}

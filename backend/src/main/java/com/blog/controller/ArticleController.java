package com.blog.controller;

import com.blog.dto.*;
import com.blog.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {
    
    private final ArticleService articleService;
    
    @GetMapping
    public ApiResponse<PageDTO<ArticleDTO>> getArticles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.getArticles(page, size));
    }
    
    @GetMapping("/{id}")
    public ApiResponse<ArticleDTO> getArticle(@PathVariable Long id) {
        return ApiResponse.success(articleService.getArticleById(id));
    }
    
    @GetMapping("/category/{categoryId}")
    public ApiResponse<PageDTO<ArticleDTO>> getArticlesByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.getArticlesByCategory(categoryId, page, size));
    }
    
    @GetMapping("/tag/{tagId}")
    public ApiResponse<PageDTO<ArticleDTO>> getArticlesByTag(
            @PathVariable Long tagId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.getArticlesByTag(tagId, page, size));
    }
    
    @GetMapping("/search")
    public ApiResponse<PageDTO<ArticleDTO>> searchArticles(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.searchArticles(keyword, page, size));
    }
    
    @GetMapping("/hot")
    public ApiResponse<List<ArticleDTO>> getHotArticles() {
        return ApiResponse.success(articleService.getHotArticles());
    }
    
    @GetMapping("/recent")
    public ApiResponse<List<ArticleDTO>> getRecentArticles() {
        return ApiResponse.success(articleService.getRecentArticles());
    }
    
    @PostMapping
    public ApiResponse<ArticleDTO> createArticle(@Valid @RequestBody ArticleCreateDTO dto) {
        return ApiResponse.success("文章创建成功", articleService.createArticle(dto));
    }
    
    @PutMapping("/{id}")
    public ApiResponse<ArticleDTO> updateArticle(
            @PathVariable Long id,
            @Valid @RequestBody ArticleCreateDTO dto) {
        return ApiResponse.success("文章更新成功", articleService.updateArticle(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return ApiResponse.success("文章删除成功", null);
    }
}

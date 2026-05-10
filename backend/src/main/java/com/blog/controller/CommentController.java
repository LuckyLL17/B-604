package com.blog.controller;

import com.blog.dto.ApiResponse;
import com.blog.dto.CommentDTO;
import com.blog.dto.PageDTO;
import com.blog.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    
    private final CommentService commentService;
    
    @GetMapping("/article/{articleId}")
    public ApiResponse<List<CommentDTO>> getCommentsByArticle(@PathVariable Long articleId) {
        return ApiResponse.success(commentService.getCommentsByArticleId(articleId));
    }
    
    @GetMapping("/article/{articleId}/page")
    public ApiResponse<PageDTO<CommentDTO>> getCommentsByArticlePaged(
            @PathVariable Long articleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.success(commentService.getCommentsByArticleIdPaged(articleId, page, size));
    }
    
    @PostMapping
    public ApiResponse<CommentDTO> createComment(@Valid @RequestBody CommentDTO dto) {
        return ApiResponse.success("评论发表成功", commentService.createComment(dto));
    }
    
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ApiResponse.success("评论删除成功", null);
    }
}

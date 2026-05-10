package com.blog.controller;

import com.blog.dto.ApiResponse;
import com.blog.dto.TagDTO;
import com.blog.service.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {
    
    private final TagService tagService;
    
    @GetMapping
    public ApiResponse<List<TagDTO>> getAllTags() {
        return ApiResponse.success(tagService.getAllTags());
    }
    
    @GetMapping("/{id}")
    public ApiResponse<TagDTO> getTag(@PathVariable Long id) {
        return ApiResponse.success(tagService.getTagById(id));
    }
    
    @PostMapping
    public ApiResponse<TagDTO> createTag(@Valid @RequestBody TagDTO dto) {
        return ApiResponse.success("标签创建成功", tagService.createTag(dto));
    }
    
    @PutMapping("/{id}")
    public ApiResponse<TagDTO> updateTag(
            @PathVariable Long id,
            @Valid @RequestBody TagDTO dto) {
        return ApiResponse.success("标签更新成功", tagService.updateTag(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ApiResponse.success("标签删除成功", null);
    }
}

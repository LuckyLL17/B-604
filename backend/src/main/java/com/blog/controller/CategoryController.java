package com.blog.controller;

import com.blog.dto.ApiResponse;
import com.blog.dto.CategoryDTO;
import com.blog.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    
    private final CategoryService categoryService;
    
    @GetMapping
    public ApiResponse<List<CategoryDTO>> getAllCategories() {
        return ApiResponse.success(categoryService.getAllCategories());
    }
    
    @GetMapping("/{id}")
    public ApiResponse<CategoryDTO> getCategory(@PathVariable Long id) {
        return ApiResponse.success(categoryService.getCategoryById(id));
    }
    
    @PostMapping
    public ApiResponse<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO dto) {
        return ApiResponse.success("分类创建成功", categoryService.createCategory(dto));
    }
    
    @PutMapping("/{id}")
    public ApiResponse<CategoryDTO> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryDTO dto) {
        return ApiResponse.success("分类更新成功", categoryService.updateCategory(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ApiResponse.success("分类删除成功", null);
    }
}

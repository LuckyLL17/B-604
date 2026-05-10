package com.blog.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ArticleDTO {
    private Long id;
    private String title;
    private String summary;
    private String content;
    private String coverImage;
    private Long categoryId;
    private String categoryName;
    private List<TagDTO> tags;
    private Integer viewCount;
    private Long commentCount;
    private Boolean published;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

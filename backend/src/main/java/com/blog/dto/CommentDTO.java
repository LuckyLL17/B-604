package com.blog.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentDTO {
    private Long id;
    
    @NotBlank(message = "昵称不能为空")
    private String nickname;
    
    private String email;
    
    @NotBlank(message = "评论内容不能为空")
    private String content;
    
    private Long articleId;
    private Long parentId;
    private Boolean approved;
    private LocalDateTime createdAt;
}

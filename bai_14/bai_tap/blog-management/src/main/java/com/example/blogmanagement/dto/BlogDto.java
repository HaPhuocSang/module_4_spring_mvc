package com.example.blogmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BlogDto {
    private Long id;
    @NotBlank(message = "Vui lòng nhập tiêu đề bài viết!")
    private String title;
    @NotBlank(message = "Vui lòng nhập nội dung bài viết!")
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @NotNull(message = "Vui lòng chọn loại bài viết!")
    private Long categoryId;
    private String categoryName;
}

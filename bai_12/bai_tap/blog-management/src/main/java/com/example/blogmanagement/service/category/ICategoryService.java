package com.example.blogmanagement.service.category;


import com.example.blogmanagement.dto.CategoryDto;

import java.util.Optional;

public interface ICategoryService {
    Iterable<CategoryDto> findAll();
    Optional<CategoryDto> findById(Long id);
    boolean save(CategoryDto category);
    boolean update(CategoryDto category);
    boolean delete(Long id);
}

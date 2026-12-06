package com.example.blogmanagement.converter;

import com.example.blogmanagement.dto.CategoryDto;
import com.example.blogmanagement.entity.Category;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CategoryToCategoryDtoConverter implements Converter<Category, CategoryDto> {

    @Override
    public CategoryDto convert(Category category) {
        return new CategoryDto(category.getId(), category.getName());
    }
}

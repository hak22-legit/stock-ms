
package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.dto.CategoryUpdateRequest;
import kh.edu.istad.stockms.mapper.CategoryMapper;
import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.repository.CategoryRepository;
import kh.edu.istad.stockms.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Transactional
    @Override
    public CategoryResponse updateCategoryIcon(Integer id, CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with id: " + id)
                );

        category.setIcon(request.icon());

        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.toCategoryResponse(updatedCategory);
    }

    @Override
    public List<CategoryResponse> filterCategories(String name, String sortBy, Sort.Direction direction) {
        Sort sort = Sort.by(direction, sortBy);

        List<Category> categories =
                categoryRepository.filterCategories(name, sort);

        return categories.stream()
                .map(categoryMapper::toCategoryResponse)
                .toList();
    }
}
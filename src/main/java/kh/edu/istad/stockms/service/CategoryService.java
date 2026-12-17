package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.dto.CategoryUpdateRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {

    CategoryResponse updateCategoryIcon(Integer id, CategoryUpdateRequest request);

    List<CategoryResponse> filterCategories(String name, String sortBy, Sort.Direction direction);

}

package kh.edu.istad.restfulapi.controller;

import kh.edu.istad.restfulapi.dto.CategoryResponse;
import kh.edu.istad.restfulapi.dto.CategoryUpdateRequest;
import kh.edu.istad.restfulapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // Update Category Icon
    @PatchMapping("/{id}/icon")
    public ResponseEntity<CategoryResponse> updateCategoryIcon(
            @PathVariable Integer id,
            @RequestBody CategoryUpdateRequest request
    ) {
        return ResponseEntity.ok(
                categoryService.updateCategoryIcon(id, request)
        );
    }

    // Filter and Sort Categories
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> filterCategories(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {
        return ResponseEntity.ok(
                categoryService.filterCategories(name, sortBy, direction)
        );
    }
}

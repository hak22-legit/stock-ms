package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateCategoryIcon() {
        Integer id = 1;
        String icon = "Makeup.png";
        categoryRepository.updateCategoryIcon(id, icon);
    }

    @Test
    void testFilterCategories() {
        String name = "";
        Sort sort = Sort.by(Sort.Direction.DESC, "id", "name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }

}

package in.ankit.services;

import java.util.List;

import in.ankit.dto.CategoryDTO;
import in.ankit.models.Category;

public interface CategoryService {
    Category createCategory(CategoryDTO category);

    Category getCategoryById(Long categoryId);

    List<Category> getAllCategories();

    Category updateCategory(Long categoryId, CategoryDTO category);

    void deleteCategory(Long categoryId);
}

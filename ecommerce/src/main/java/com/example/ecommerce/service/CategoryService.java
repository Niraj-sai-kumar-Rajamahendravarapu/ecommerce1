package com.example.ecommerce.service;

import com.example.ecommerce.model.Category;
import java.util.List;
import java.util.Optional;

/**
 * Interface defining the contract for category-related operations.
 */
public interface CategoryService {

    /**
     * Creates or updates a category.
     * @param category The category to save
     * @return The saved category
     */
    Category saveCategory(Category category);

    /**
     * Finds all categories.
     * @return A list of all categories
     */
    List<Category> findAllCategories();

    /**
     * Finds a category by its ID.
     * @param id The ID of the category
     * @return An Optional containing the category, if found
     */
    Optional<Category> findCategoryById(Long id);

    /**
     * Deletes a category by its ID.
     * @param id The ID of the category to delete
     */
    void deleteCategoryById(Long id);
}

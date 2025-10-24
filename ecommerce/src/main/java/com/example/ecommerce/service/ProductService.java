package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import java.util.List;
import java.util.Optional;

/**
 * Interface defining the contract for product-related operations.
 */
public interface ProductService {

    /**
     * Creates or updates a product.
     * @param product The product to save
     * @return The saved product
     */
    Product saveProduct(Product product);

    /**
     * Finds all products.
     * @return A list of all products
     */
    List<Product> findAllProducts();

    /**
     * Finds a product by its ID.
     * @param id The ID of the product
     * @return An Optional containing the product, if found
     */
    Optional<Product> findProductById(Long id);

    /**
     * Deletes a product by its ID.
     * @param id The ID of the product to delete
     */
    void deleteProductById(Long id);

    /**
     * Finds all products belonging to a specific category.
     * @param categoryId The ID of the category
     * @return A list of products
     */
    List<Product> findProductsByCategoryId(Long categoryId);
}

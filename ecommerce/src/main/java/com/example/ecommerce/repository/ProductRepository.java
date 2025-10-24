package com.example.ecommerce.repository;

import com.example.ecommerce.model.Category;
import com.example.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA repository for the Product entity.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Finds all products belonging to a specific category.
     * This is a query method. Spring Data JPA automatically creates
     * the SQL query based on the method name.
     * "findBy" + "Category" (the field in the Product model)
     *
     * @param category The category entity to search by
     * @return A list of Products in that category
     */
    List<Product> findByCategory(Category category);

}



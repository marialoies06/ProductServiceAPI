package com.example.ProductService.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ProductService.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Custom query to find products with cost more than 5000
    @Query("Select p from Product p where p.product_price > :minCost")
    List<Product> findProductsByPriceGreaterThan(@Param("minCost") Double minCost);

    // Alternative method using Spring Data JPA naming convention

//    @Override
//    List<Product> findByProductCostGreaterThan(Double minCost);
}

package com.example.ProductService.service;

import java.util.List;

import com.example.ProductService.dtos.ProductDTO;

public interface ProductService {
    ProductDTO createProduct(ProductDTO productDTO);
    ProductDTO getProductById(Long id);
    List<ProductDTO> getAllProducts();
    List<ProductDTO> getProductCostingMoreThan(Double minCost);
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    void deleteProductById(Long id);
}

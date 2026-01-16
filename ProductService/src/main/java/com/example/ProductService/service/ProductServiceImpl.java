package com.example.ProductService.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ProductService.dtos.ProductDTO;
import com.example.ProductService.model.Product;
import com.example.ProductService.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Helper method to convert Product to ProductDTO
    private ProductDTO convertoDTO(Product product){
        return new ProductDTO(
                product.getProduct_id(),
                product.getProduct_name(),
                product.getProduct_price()
        );
    }

    // Helper method to convert ProductDTO to Product
    private Product convertoEntity(ProductDTO productDTO){
        Product product = new Product();
        product.setProduct_id(productDTO.getProduct_id());
        product.setProduct_name(productDTO.getProduct_name());
        product.setProduct_price(productDTO.getProduct_price());
        return product;
    }

    @Override
    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = convertoEntity(productDTO);
        Product savedProduct = productRepository.save(product);
        return convertoDTO(savedProduct);
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id).
                orElseThrow(()->new RuntimeException("product not found with id "+id));
        return convertoDTO(product);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository
                .findAll()
                .stream()
                .map(this::convertoDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductCostingMoreThan(Double minCost) {
        //using cutom query method
        List<Product> products = productRepository.findProductsByPriceGreaterThan(minCost);
        return products
                .stream()
                .map(this::convertoDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product existingProduct = productRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("product not found with id "+id));
        existingProduct.setProduct_price(productDTO.getProduct_price());
        existingProduct.setProduct_name(productDTO.getProduct_name());

        Product updatedProduct = productRepository.save(existingProduct);
        return convertoDTO(updatedProduct);
    }

    @Override
    public void deleteProductById(Long id) {
        if(!productRepository.existsById(id)){
            throw new RuntimeException("product not found with id "+id);
        }
        productRepository.deleteById(id);
    }
}
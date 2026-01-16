package com.example.ProductService.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long product_id;
    @NotBlank(message = "product name is required")
    private String product_name;
    @NotNull(message = "Product cost is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Product cost must be greater than or equal to 0")

    private Double product_price;
}





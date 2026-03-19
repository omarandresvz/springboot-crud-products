package com.omar.portafolio.app.springboot_crud.mappers;

import com.omar.portafolio.app.springboot_crud.dtos.ProductRequest;
import com.omar.portafolio.app.springboot_crud.dtos.ProductResponse;
import com.omar.portafolio.app.springboot_crud.entities.Product;

public class ProductMapper {
    
    public static Product toEntity(ProductRequest request) {

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        return product;
    }

    public static ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }
}

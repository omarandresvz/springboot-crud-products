package com.omar.portafolio.app.springboot_crud.services;

import java.util.List;
import com.omar.portafolio.app.springboot_crud.dtos.ProductRequest;
import com.omar.portafolio.app.springboot_crud.dtos.ProductResponse;

public interface ProductService {

    List<ProductResponse> findAll();

    ProductResponse findById(Long id);

    ProductResponse save(ProductRequest request);

    void delete(Long id);

    ProductResponse update(Long id, ProductRequest request);
    

}

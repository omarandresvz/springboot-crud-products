package com.omar.portafolio.app.springboot_crud.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.omar.portafolio.app.springboot_crud.dtos.ProductRequest;
import com.omar.portafolio.app.springboot_crud.dtos.ProductResponse;
import com.omar.portafolio.app.springboot_crud.entities.Product;
import com.omar.portafolio.app.springboot_crud.exceptions.ResourceNotFoundException;
import com.omar.portafolio.app.springboot_crud.mappers.ProductMapper;
import com.omar.portafolio.app.springboot_crud.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    
    @Autowired 
    ProductRepository repository;

    @Transactional(readOnly = true)
    @Override
    public List<ProductResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public ProductResponse findById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return ProductMapper.toResponse(product);
    }

    @Transactional
    @Override
    public ProductResponse save(ProductRequest request) {
        
        Product product = ProductMapper.toEntity(request);

        Product saved = repository.save(product);

        return ProductMapper.toResponse(saved);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        repository.delete(product);
    }

    @Transactional
    @Override
    public ProductResponse update(Long id, ProductRequest request) {

        Product productDb = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        productDb.setName(request.getName());
        productDb.setPrice(request.getPrice());
        productDb.setDescription(request.getDescription());

        Product updatedProduct = repository.save(productDb);

        return ProductMapper.toResponse(updatedProduct);
    }

}

package com.omar.portafolio.app.springboot_crud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.omar.portafolio.app.springboot_crud.entities.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{
    

}

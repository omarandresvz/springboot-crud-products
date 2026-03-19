package com.omar.portafolio.app.springboot_crud.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 45, message = "Máximo 45 caracteres")
    private String name;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 250, message = "Máximo 250 caracteres")
    private String description;

    @NotNull(message = "El precio es obligatorio")
    //@Positive(message = "Debe ser mayor que 0")
    @Min(value = 1, message = "El precio debe ser mayor o igual a 1")
    private Integer price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    
}
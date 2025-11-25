package com.project.simplewebapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
    
    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3, max = 20, message = "Name must be 3 to 20 characters long")
    private String name;

    @Min(value = 10, message = "Price must be non-negative and at least 10")
    @Positive(message = "Price must be positive")
    @NotNull(message = "Price cannot be null")
    private Double price;


}

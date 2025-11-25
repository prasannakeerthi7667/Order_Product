package com.project.simplewebapp.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderDTO {  

    @NotBlank(message="status cannot be Empty")
    private String status;

    @NotNull(message = "product ids cannot be null")
    private List<Integer> productIds;

}

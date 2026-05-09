package com.tss.orderapp.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductRequestDto {
    @NotBlank
    @Size(max = 150)
    private String name;

    @NotNull
    @Positive
    private Double price;
}

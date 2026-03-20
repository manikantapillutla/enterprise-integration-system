package com.siri.orderservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class OrderRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String product;

    @NotNull
    private Double price;
}
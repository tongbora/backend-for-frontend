package com.tongbora.productservice.dto;

public record ProductResponse(
        String productName,
        String productDescription,
        double price
) {
}

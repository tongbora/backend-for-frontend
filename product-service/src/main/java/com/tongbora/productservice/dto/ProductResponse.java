package com.tongbora.productservice.dto;

public record ProductResponse(
        String uuid,
        String productName,
        String productDescription,
        double price
) {
}

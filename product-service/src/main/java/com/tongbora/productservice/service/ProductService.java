package com.tongbora.productservice.service;

import com.tongbora.productservice.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();
}

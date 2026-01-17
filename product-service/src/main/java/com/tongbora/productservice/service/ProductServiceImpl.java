package com.tongbora.productservice.service;

import com.tongbora.productservice.dto.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService{
    @Override
    public List<ProductResponse> getAllProducts() {
        return List.of(
                new ProductResponse("Product 1", UUID.randomUUID().toString(), "Description for product 1", 10.0),
                new ProductResponse("Product 2", UUID.randomUUID().toString(),"Description for product 2", 20.0),
                new ProductResponse("Product 3",UUID.randomUUID().toString(), "Description for product 3", 30.0)
        );
    }
}

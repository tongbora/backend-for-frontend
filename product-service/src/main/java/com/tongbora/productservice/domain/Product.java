package com.tongbora.productservice.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Product {
    String id;
    String uuid;
    String productName;
    String productDescription;
    double price;
}

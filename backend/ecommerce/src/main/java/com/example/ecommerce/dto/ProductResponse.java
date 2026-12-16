package com.example.ecommerce.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    Long id;
    String name;
    String description;
    BigDecimal price;
    int stock;
    String categoryName;
    //Response (server → client): the client needs something readable, like "Electronics", to display. Returning the name saves the frontend an extra request to look up the category.
}

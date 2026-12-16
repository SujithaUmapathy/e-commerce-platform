package com.example.ecommerce.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest
{
    String name;
    String description;
    BigDecimal price;
    int stock;
    Long categoryId;
    //Request (client → server): the client only knows the category's ID, because that's what it selects from a dropdown. It sends categoryId, and the service looks up the actual Category row.

}

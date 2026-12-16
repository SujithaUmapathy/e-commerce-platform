package com.example.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;

//category like bath, fashion
//each category can have many products
//Keeping categories as reference data
//Products just validate that the categoryId exists.
@Data
@Entity
public class Category
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    //no need bidirectional bcoz category don't need product details
}

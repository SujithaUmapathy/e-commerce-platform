package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ProductRequest;
import com.example.ecommerce.dto.ProductResponse;
import com.example.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/product")
public class ProductController
{
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    //@Valid runs the vals
    // idation annotations on ProductRequest, so a blank name or negative stock is rejected before it reaches the service.
    public ProductResponse create(@Valid @RequestBody ProductRequest productRequest)
    {
        return productService.create(productRequest);
    }
    @GetMapping("/ListAllProducts")
    public List<ProductResponse> getAllProducts()
    {
        return productService.getAllProducts();
    }
    @PutMapping("/update/{id}")
    public ProductResponse update(@PathVariable Long id,@RequestBody ProductRequest productRequest)
    {
        return productService.update(id,productRequest);
    }
}

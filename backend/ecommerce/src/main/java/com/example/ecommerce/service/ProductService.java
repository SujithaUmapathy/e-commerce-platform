package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductRequest;
import com.example.ecommerce.dto.ProductResponse;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService
{
    //need both repo details for product resposne
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    public ProductService(ProductRepository productRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    @Transactional
    public ProductResponse create(ProductRequest productRequest)
    {
        Product product=new Product();
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setStock(productRequest.getStock());
        product.setPrice(productRequest.getPrice());
        //category is FK
        if(productRequest.getCategoryId()!=null)
        {
            Category category=categoryRepo.findById(productRequest.getCategoryId()).orElseThrow(()->new ResourceNotFoundException("Category Not found:"+productRequest.getCategoryId()));
            product.setCategory(category);
        }
        //save product details
        Product saved = productRepo.save(product);

        //
        ProductResponse response=new ProductResponse();
        response.setId(saved.getId());
        response.setPrice(saved.getPrice());
        response.setName(saved.getName());
        response.setDescription(saved.getDescription());
        response.setStock(saved.getStock());
        //might throw null pointer exception so handle it
        if(saved.getCategory()!=null) //it throws a NullPointerException when the product has no category.
        {
            response.setCategoryName(saved.getCategory().getName());
        }
        return response;
    }

    public List<ProductResponse> getAllProducts()
    {
        List<Product> products =productRepo.findAll();
        List<ProductResponse> response=new ArrayList<>();
        for(Product product:products )
        {
            response.add(toResponse(product));
        }
        return response;
    }
    @Transactional
    public ProductResponse update(Long id,ProductRequest productRequest)
    {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setStock(productRequest.getStock());
        product.setPrice(productRequest.getPrice());

        //category is FK
        if(productRequest.getCategoryId()!=null)
        {
            Category category=categoryRepo.findById(productRequest.getCategoryId()).orElseThrow(()->new ResourceNotFoundException("Category Not found:"+productRequest.getCategoryId()));
            product.setCategory(category);
        }
        //save product details
        Product saved = productRepo.save(product);
        //No need save() call. findById returns a managed entity inside the @Transactional method, so Hibernate writes the changes on commit.


        return toResponse(product);

    }

    private ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());
        if (product.getCategory() != null) {
            response.setCategoryName(product.getCategory().getName());
        }
        return response;
    }



}

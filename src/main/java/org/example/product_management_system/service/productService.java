package org.example.product_management_system.service;

import org.example.product_management_system.model.productModel;
import org.example.product_management_system.repository.productRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class productService {

    private productRepository repository;

    public productService(productRepository repository) {
        this.repository = repository;
    }

    public  productModel addproduct(productModel product){
        return repository.save(product);
    }

    //Display product
    @GetMapping("/products")

    public List<productModel> getproducts(){
        return repository.findAll();
    }

    //update
    public productModel updateproducts(String id , productModel product){
        productModel existingProduct = repository.findById(id)
                .orElseThrow(()->new RuntimeException("No product Found"));
        existingProduct.setProduct_name(product.getProduct_name());
        existingProduct.setProduct_Quantity(product.getProduct_Quantity());

        return repository.save(existingProduct);
    }

    //Delete
    public productModel deleteproducts(String id , productModel product){
        productModel existingProduct = repository.findById(id)
                .orElseThrow(()->new RuntimeException("No product Found"));
        repository.delete(existingProduct);
        return existingProduct;
    }
}
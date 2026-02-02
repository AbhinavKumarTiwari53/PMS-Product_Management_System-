package org.example.product_management_system.controller;


import org.example.product_management_system.model.productModel;
import org.example.product_management_system.service.productService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class productController {

    @GetMapping("/")
    public String home(){
        return "This is Home Page.";
    }

    private final productService service;

    public productController(productService service) {
        this.service = service;
    }

    @PostMapping("/add-product")
    public productModel addStart(@RequestBody productModel product){
        return service.addproduct(product);
    }


    @GetMapping("/products")
    public List<productModel> getproducts(){
        return service.getproducts();
    }

    @PutMapping("/update/{id}")
    public productModel updateproduct(@PathVariable String id, @RequestBody productModel product){
        return service.updateproducts(id,product);
    }

    @DeleteMapping("/delete/{id}")
    public productModel deleteproduct(@PathVariable String id, @RequestBody productModel product){
        return service.deleteproducts(id,product);
    }
}

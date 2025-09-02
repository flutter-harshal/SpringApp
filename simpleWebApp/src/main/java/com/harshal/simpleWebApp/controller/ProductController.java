package com.harshal.simpleWebApp.controller;

import com.harshal.simpleWebApp.model.Product;
import com.harshal.simpleWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProduct(){
        return service.getProducts() ;
    }

   @GetMapping("/products/{proId}")
    public Product getProductsById(@PathVariable int proId){
        return service.getProductsById(proId);
    }

    @PostMapping("/products")
    public  void  addProduct(@RequestBody Product prod){
        System.out.println(prod);
        service.addProduct(prod);


    }
}

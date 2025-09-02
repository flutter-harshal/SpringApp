package com.harshal.simpleWebApp.service;

import com.harshal.simpleWebApp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101,"Iphone", 50000),
            new Product(102,"Canon Camera",70000)
            ));

    public List<Product> getProducts(){
        return products;


    }


    public Product getProductsById(int proId) {
        return products.stream()
                .filter(product -> product.getProId() == proId)
                .findFirst().get();
    }

    public  void addProduct(Product prod){
        products.add(prod);
    }
}

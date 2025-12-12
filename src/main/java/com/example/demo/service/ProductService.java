package com.example.demo.service;

import com.example.demo.entity.Card;
import com.example.demo.entity.Product;

import java.util.List;

public interface ProductService {
    Product save(Product user);
    Product update(Product user, int id);
    Product findById(int id);
    void deleteById(int id);
    List<Product> findAll();
    void buyProduct(int id);
    List<Product> purchacedProducts();
Card getCard();
}

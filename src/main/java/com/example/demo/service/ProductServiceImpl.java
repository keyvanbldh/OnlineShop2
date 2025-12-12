package com.example.demo.service;

import com.example.demo.entity.Card;
import com.example.demo.entity.Product;
import com.example.demo.repository.CardRepository;
import com.example.demo.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private ProductRepository productRepository;
    private CardRepository cardRepository;
    private Card card;

    public ProductServiceImpl(ProductRepository productRepository, CardRepository cardRepository, Card card) {
        this.productRepository = productRepository;
        this.cardRepository = cardRepository;
        this.card = card;
    }

    @Override
    public Product save(Product product) {
        Product product1 = productRepository.save(product);
        return product1;
    }

    @Override
    public Product update(Product product, int id) {
        Product product1 = productRepository.findById(id).get();
        product1.setName(product.getName());
        product1.setPrice(product.getPrice());
        product1.setQuantity(product.getQuantity());
        productRepository.save(product1);
        return product1;
    }

    @Override
    public Product findById(int id) {
        Product product = productRepository.findById(id).get();
        return product;
    }

    @Override
    public void deleteById(int id) {
        Product product = productRepository.findById(id).get();
        productRepository.delete(product);

    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    @Transactional
    public void buyProduct(int id) {
        Product product = productRepository.findById(id).get();
        product.setQuantity(product.getQuantity() - 1);
        card.addProduct(product);
        card.setBalance(card.getBalance() - product.getPrice());
        cardRepository.save(card);
        productRepository.save(product);

    }

    @Override
    public List<Product> purchacedProducts() {
        List<Product> products = card.getProducts();
        return products;
    }

    @Override
    public Card getCard() {
        return card;
    }
}

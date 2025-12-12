package com.example.demo.controller;

import com.example.demo.entity.Card;
import com.example.demo.entity.Product;
import com.example.demo.entity.Users;
import com.example.demo.service.ProductService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/cards")
public class CardController {
    private ProductService productService;

    public CardController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/showCard")
    public String showCard(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Users users = (Users) authentication.getPrincipal();
        double userBalance = users.getBalance();
        List<Product> products = productService.purchacedProducts();
        model.addAttribute("products", products);
        Card card = productService.getCard();
        Double totalPrice = card.getProducts().stream().mapToDouble(Product::getPrice).sum();
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("balance", userBalance - totalPrice);
        model.addAttribute("initialBalance", userBalance);
        model.addAttribute("user", username);
        return "card";
    }
}

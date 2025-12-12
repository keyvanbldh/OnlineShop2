package com.example.demo.controller;

import com.example.demo.entity.Card;
import com.example.demo.entity.Product;
import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.MyUserSecurity;
import com.example.demo.service.ProductService;
import com.example.demo.service.UsersService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;
    private Card card;
    private UsersService usersService;
    private UserRepository userRepository;
    private MyUserSecurity myUserSecurity;

    public ProductController(ProductService productService, Card card, UsersService usersService, UserRepository userRepository, MyUserSecurity myUserSecurity) {
        this.productService = productService;
        this.card = card;
        this.usersService = usersService;
        this.userRepository = userRepository;
        this.myUserSecurity = myUserSecurity;
    }

    @GetMapping("/list")
    public String findAll(Model model) {
        List<Product> products = productService.findAll();
        model.addAttribute("products", products);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null ||
                !authentication.isAuthenticated() ||
                authentication.getPrincipal().equals("anonymousUser")) {
            model.addAttribute("role", "Guest");
            model.addAttribute("name", "anonymous");
            return "list";
        }
            String name = authentication.getName();
            Users users = (Users) myUserSecurity.loadUserByUsername(name);
            String role = users.getRole();
            model.addAttribute("role", role);
            model.addAttribute("name", name);

            return "list";

        }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        Product product1 =  productService.save(product);
        return "redirect:/products/list";
    }

    @GetMapping("/delete")
    public String deleteProduct(@RequestParam("productId") int id) {
        productService.deleteById(id);
        System.out.println("product " + id + " has been deleted");
        return "redirect:/products/list";
    }

    @GetMapping("/showFormForUpdate")
    public String updateProduct(@RequestParam("productId") int id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "form";
    }

    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model model) {
        model.addAttribute("product", new Product());
        return "form";
    }

    @GetMapping("/buy")
    public String buyProduct(@RequestParam("productId") int id) {
        productService.buyProduct(id);
        return "redirect:/products/list";
    }

}

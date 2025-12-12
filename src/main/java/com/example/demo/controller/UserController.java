package com.example.demo.controller;

import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UsersService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {
    private UserRepository userRepository;
    private UsersService usersService;

    public UserController(UserRepository userRepository, UsersService usersService) {
        this.userRepository = userRepository;
        this.usersService = usersService;
    }

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new Users());
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new Users());
        return "signup";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute Users user) {
        usersService.saveUsers(user);
        return "redirect:/products/list";
    }


    @GetMapping("/increaseBalanceForm")
    public String increaseBalanceForm(Model model) {
        Users users = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        model.addAttribute("userBalance", users.getBalance());
        return "increaseBalanceForm";
    }

    @PostMapping("/increaseBalance")
    public String saveUserBalance(@RequestParam("amount") double amount) {
        Users loggedInUser = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Users user = userRepository.findById(loggedInUser.getId())
                .orElseThrow();
        user.setBalance(amount);
        userRepository.save(user);
        Authentication newAuthentication = new UsernamePasswordAuthenticationToken(user, user.getPassword(), user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(newAuthentication);
        return "redirect:/products/list";
    }
}
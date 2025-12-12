package com.example.demo.service;

import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersServiceImpl implements UsersService{
    private UserRepository userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public UsersServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }


    @Override
    public Users saveUsers(Users users) {
        Users users1 = new Users();
        users1.setUsername(users.getUsername());
        users1.setPassword(bCryptPasswordEncoder.encode(users.getPassword()));
        users1.setRole(users.getRole());
        users1.setBalance(users.getBalance());
        userRepository.save(users1);
        return users1;

    }
}

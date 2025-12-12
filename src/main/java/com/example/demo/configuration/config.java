package com.example.demo.configuration;

import com.example.demo.entity.Card;
import com.example.demo.service.MyUserSecurity;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class config {
    private MyUserSecurity myUserSecurity;

    public config(MyUserSecurity myUserSecurity) {
        this.myUserSecurity = myUserSecurity;
    }

    @Bean
    public Card card() {
        return new Card(100000, "Mellat", 100000);
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/products/list",
                                "/products/list/**",
                                "/users/login",
                                "/users/signup",
                                "/users/saveUser",
                                "/products/buy"
                        ).permitAll()

                        .requestMatchers("/products/save").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/products/delete").hasRole("MANAGER")
                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/users/login")
                        .loginProcessingUrl("/login") // مهم
                        .defaultSuccessUrl("/products/list", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/products/list")
                        .permitAll()
                )

                .authenticationProvider(daoAuthenticationProvider()); // مهم

        return http.build();
    }



    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(myUserSecurity);
        daoAuthenticationProvider.setPasswordEncoder(bCryptPasswordEncoder());
        return daoAuthenticationProvider;
    }


}

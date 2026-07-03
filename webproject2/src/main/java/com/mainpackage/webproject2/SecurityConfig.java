package com.mainpackage.webproject2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public  PasswordEncoder passwordEncoder(){
        //Το Bcrypt διαχειριζεται αυτοματα το salt εσωτερικα
        return new BCryptPasswordEncoder();
    }

}

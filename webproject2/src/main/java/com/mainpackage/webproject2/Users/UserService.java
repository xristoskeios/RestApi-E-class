package com.mainpackage.webproject2.Users;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;


    public void registerUser(Users user) {

        String rawPassword = user.getPassword();

        String hashedPassword = passwordEncoder.encode(rawPassword);

        user.setPassword(hashedPassword);
        userRepository.save(user);
    }
}

package com.mainpackage.webproject2.Secretaries;

import com.mainpackage.webproject2.LoginRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secretary")
public class SecretariesController {


    private final SecretariesService secretariesService;

    public SecretariesController(SecretariesService secretariesService) {
        this.secretariesService = secretariesService;
    }

    @PostMapping("/login")
    public  ResponseEntity<String> login(@RequestBody LoginRequest request) {


        boolean isSuccess = secretariesService.loginSecretary(request.getUsername(),request.getPassword());

        if (isSuccess) {
            return ResponseEntity.ok("Login Successful! Καλώς ορίσατε.");
        } else {
            return ResponseEntity.status(401).body("Λάθος username ή password.");
        }
    }
}


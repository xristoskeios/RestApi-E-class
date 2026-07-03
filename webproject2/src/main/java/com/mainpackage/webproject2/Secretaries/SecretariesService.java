package com.mainpackage.webproject2.Secretaries;

import com.mainpackage.webproject2.Secretaries.Secretaries;
import com.mainpackage.webproject2.Secretaries.SecretariesRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SecretariesService {

    private final SecretariesRepository secretariesRepository;


    public SecretariesService(SecretariesRepository secretariesRepository) {
        this.secretariesRepository = secretariesRepository;
    }


    public boolean loginSecretary(String username , String password){

        Optional<Secretaries> secretary = secretariesRepository.findByUsernameAndPassword(username,password);

        return secretary.isPresent();
    }
}

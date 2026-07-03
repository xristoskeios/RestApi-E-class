package com.mainpackage.webproject2.Secretaries;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SecretariesRepository extends JpaRepository<Secretaries,Long> {
    Optional<Secretaries> findByUsernameAndPassword(String username, String password);
    Optional<Secretaries>  findByUsername(String username);
}

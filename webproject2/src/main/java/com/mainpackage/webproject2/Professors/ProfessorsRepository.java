package com.mainpackage.webproject2.Professors;

import com.mainpackage.webproject2.Professors.Professors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfessorsRepository extends JpaRepository<Professors,Long> {


    Optional<Professors> findByUsername(String username);
}

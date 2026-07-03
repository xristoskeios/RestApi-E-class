package com.mainpackage.webproject2;


import com.mainpackage.webproject2.Professors.Professors;
import com.mainpackage.webproject2.Professors.ProfessorsRepository;
import com.mainpackage.webproject2.Secretaries.Secretaries;
import com.mainpackage.webproject2.Secretaries.SecretariesRepository;
import com.mainpackage.webproject2.Students.StudentRepository;
import com.mainpackage.webproject2.Students.Students;
import com.mainpackage.webproject2.Users.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RegistrationController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ProfessorsRepository professorsRepository;

    @Autowired
    private SecretariesRepository secretariesRepository;

    @PostMapping("/api/register/student")
    public ResponseEntity<?> registerStudent(@RequestBody RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Το όνομα χρήστη χρησιμοποιείται ήδη!"));
        }

        String hashedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        Students student = new Students(
                request.getUsername(),
                request.getFirstName(),
                request.getLastName(),
                request.getDepartment(),
                request.getAm() != null ? request.getAm() : 0,
                hashedPassword,
                request.getEmail()
        );
        studentRepository.save(student);

        return ResponseEntity.ok(Map.of("message", "Επιτυχής εγγραφή φοιτητή!"));
    }

    @PostMapping("/api/register/secretary")
    public ResponseEntity<?> registerSecretary(@RequestBody RegisterRequest request) {

        if (secretariesRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Το όνομα χρήστη χρησιμοποιείται ήδη!"));
        }

        String hashedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        Secretaries secretary = new Secretaries(
                request.getUsername(),
                request.getFirstName(),
                request.getLastName(),
                hashedPassword,
                request.getDepartment(),
                request.getEmail()
        );
        secretariesRepository.save(secretary);

        return ResponseEntity.ok(Map.of("message", "Επιτυχής εγγραφή γραμματείας!"));
    }

    @PostMapping("/api/register/professor")
    public ResponseEntity<?> registerProfessor(@RequestBody RegisterRequest request) {

        if (professorsRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Το όνομα χρήστη χρησιμοποιείται ήδη!"));
        }

        String hashedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        Professors professor = new Professors(
                request.getUsername(),
                request.getFirstName(),
                request.getLastName(),
                hashedPassword,
                request.getDepartment(),
                request.getEmail()
        );
        professorsRepository.save(professor);

        return ResponseEntity.ok(Map.of("message", "Επιτυχής εγγραφή καθηγητή!"));
    }

}

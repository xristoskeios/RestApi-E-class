package com.mainpackage.webproject2;

import com.mainpackage.webproject2.Users.UserRepository;
import com.mainpackage.webproject2.Users.Users;
import jakarta.servlet.http.HttpSession;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    // Το login δέχεται πλέον JSON (ή form data ανάλογα με το app.js)
    // Εδώ το ρυθμίζουμε να δέχεται ένα Map για να διαβάζει το JSON payload του app.js
    @PostMapping("/login")
    public ResponseEntity<?> handleLogin(@RequestBody Map<String, String> loginData, HttpSession session) {
        String username = loginData.get("username");
        String password = loginData.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Συμπληρώστε username και password."));
        }

        Optional<Users> userOpt = userRepository.findByUsername(username.trim());

        // Αν δεν υπάρχει ο χρήστης
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Λάθος όνομα χρήστη ή κωδικός."));
        }

        Users user = userOpt.get();

        // Έλεγχος κωδικού με BCrypt
        if (!BCrypt.checkpw(password, user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Λάθος όνομα χρήστη ή κωδικός."));
        }

        // Αποθήκευση στο Session (Όπως ακριβώς το ελέγχουν και οι άλλοι controllers)
        session.setAttribute("userId", user.getId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("role", user.getRole());

        // Επιστρέφουμε τα στοιχεία σε JSON μορφή ώστε το app.js να διαβάσει το user.role!
        return ResponseEntity.ok(Map.of(
                "username", user.getUsername(),
                "role", user.getRole()
        ));
    }

    // Logout endpoint που καλείται από το app.js
    @PostMapping("/logout")
    public ResponseEntity<?> handleLogout(HttpSession session) {
        session.invalidate(); // Διαγραφή session
        return ResponseEntity.ok(Map.of("message", "Αποσυνδεθήκατε επιτυχώς."));
    }
}
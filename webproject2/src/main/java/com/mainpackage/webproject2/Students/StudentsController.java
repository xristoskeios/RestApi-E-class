import ch.qos.logback.core.model.Model;
import com.mainpackage.webproject2.Grades.Grades;
import com.mainpackage.webproject2.Students.StudentsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentsController {

    @Autowired
    private StudentsService studentsService;

    // 1. Συνολική Βαθμολογία
    @GetMapping("/my-grades")
    public String viewAllGrades(HttpSession session, Model model) {
        Long loggedInUserId = (Long) session.getAttribute("userId");
        if (loggedInUserId == null) return "redirect:/login"; // Αν δεν είναι συνδεδεμένος, διώξτον

        List<Grades> grades = studentsService.ViewAllGrades(loggedInUserId);

        // Στέλνουμε τη λίστα απευθείας στο HTML!
        model.addAttribute("gradesList", grades);

        return "student-grades"; // Θα ανοίξει το αρχείο student-grades.html
    }

    // 2. Βαθμολογία ανά Εξάμηνο
    @GetMapping("/my-grades-per-semester")
    public String viewGradesPerSemester(@RequestParam(value = "semester", required = false, defaultValue = "1") int semester,
                                        HttpSession session, Model model) {
        Long loggedInUserId = (Long) session.getAttribute("userId");
        if (loggedInUserId == null) return "redirect:/login";

        List<Grades> grades = studentsService.ViewGradesPerSemester(loggedInUserId, semester);

        model.addAttribute("gradesList", grades);
        model.addAttribute("currentSemester", semester); // Για να θυμάται ποιο εξάμηνο διάλεξε

        return "student-semester"; // Θα ανοίξει το αρχείο student-semester.html
    }
}
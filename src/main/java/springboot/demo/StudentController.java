package springboot.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {

    @GetMapping("/")
    public String index(Model model) {
        Studentmodel student = new Studentmodel("Bryan", "Ilmu taniiiiiiiiiiiiiiiiiiiiiiiiii", 67, 1.4);
        model.addAttribute("student", student);
        return "index";
    }
}
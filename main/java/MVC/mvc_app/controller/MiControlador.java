package MVC.mvc_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MiControlador {

    @GetMapping("/saludo")
    public String saludar(Model model) {
        model.addAttribute("mensaje", "¡Hola Mundo desde Spring Boot!");
        model.addAttribute("nombre", "Estudiante");
        return "saludo";
    }
}
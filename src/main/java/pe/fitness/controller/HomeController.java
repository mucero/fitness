package pe.fitness.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/menuprincipal"})
    public String mostrarMenuPrincipal() {
        return "menuprincipal"; 
    }

    @GetMapping("/entrenadores")
    public String irAGestionEntrenador() {
        return "redirect:/entrenador/gestionEntrenador"; 
    }
    
    /*
    @GetMapping("/clientes")
    public String irAGestionClientes() {
        return "redirect:/clientes";  
    }
   */
}

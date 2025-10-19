package pe.fitness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.fitness.entity.Cliente;
import pe.fitness.repository.ClienteRepository;
import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("mensaje", "Módulo Clientes funcionando!");
        return "clientes/listado";
    }
}
package pe.fitness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.fitness.entity.Entrenador;
import pe.fitness.repository.EntrenadorRepository;
import java.util.Optional;

@Controller
@RequestMapping("/entrenador")
public class EntrenadorController {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    // 🟢 Página principal de gestión de entrenadores
    @GetMapping("/gestion")
    public String listarEntrenadores(Model model) {
        model.addAttribute("listaEntrenadores", entrenadorRepository.findAll());
        return "entrenador/gestionEntrenador";
    }

    // 🟢 Mostrar formulario de registro
    @GetMapping("/registrar")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "entrenador/registrarEntrenador";
    }

    // 🟢 Registrar entrenador
    @PostMapping("/registrar")
    public String registrarEntrenador(@ModelAttribute Entrenador entrenador) {
        entrenadorRepository.save(entrenador);
        return "redirect:/entrenador/gestion";
    }

    // 🟢 Buscar entrenador por ID
    @GetMapping("/buscar")
    public String buscarEntrenadorPorId(@RequestParam("id") int id, Model model) {
        Optional<Entrenador> entrenadorOpt = entrenadorRepository.findById(id);
        if (entrenadorOpt.isPresent()) {
            model.addAttribute("entrenadorEncontrado", entrenadorOpt.get());
        } else {
            model.addAttribute("mensaje", "No se encontró el entrenador con ID: " + id);
        }
        model.addAttribute("listaEntrenadores", entrenadorRepository.findAll());
        return "entrenador/gestionEntrenador";
    }

    // 🟢 Mostrar formulario de edición
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") int id, Model model) {
        Optional<Entrenador> entrenadorOpt = entrenadorRepository.findById(id);
        if (entrenadorOpt.isPresent()) {
            model.addAttribute("entrenador", entrenadorOpt.get());
            return "entrenador/actualizarEntrenador";
        } else {
            return "redirect:/entrenador/gestion";
        }
    }

    // 🟢 Actualizar entrenador
    @PostMapping("/actualizar")
    public String actualizarEntrenador(@ModelAttribute Entrenador entrenador) {
        entrenadorRepository.save(entrenador);
        return "redirect:/entrenador/gestion";
    }

    // 🟠 Eliminar entrenador
    @GetMapping("/eliminar/{id}")
    public String eliminarEntrenador(@PathVariable("id") int id) {
        entrenadorRepository.deleteById(id);
        return "redirect:/entrenador/gestion";
    }

    // 🟢 Cambiar estado (habilitar / deshabilitar)
    @GetMapping("/cambiarEstado/{id}")
    public String cambiarEstado(@PathVariable("id") int id) {
        Optional<Entrenador> entrenadorOpt = entrenadorRepository.findById(id);
        if (entrenadorOpt.isPresent()) {
            Entrenador entrenador = entrenadorOpt.get();
            if ("HABILITADO".equalsIgnoreCase(entrenador.getEstado())) {
                entrenador.setEstado("DESHABILITADO");
            } else {
                entrenador.setEstado("HABILITADO");
            }
            entrenadorRepository.save(entrenador);
        }
        return "redirect:/entrenador/gestion";
    }
}


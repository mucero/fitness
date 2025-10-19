package pe.fitness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.fitness.entity.Plan;
import pe.fitness.repository.PlanRepository;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/planes")
public class PlanController {
    
    @Autowired
    private PlanRepository planRepository;
    
    // 🏠 Página principal de planes - LISTAR
    @GetMapping
    public String listarPlanes(Model model) {
        List<Plan> planes = planRepository.findAllByOrderByPrecioSolesAsc();
        model.addAttribute("planes", planes);
        model.addAttribute("plan", new Plan()); // Para el formulario modal
        return "planes/listado";
    }
    
    // ➕ Mostrar formulario para NUEVO plan
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("plan", new Plan());
        model.addAttribute("esNuevo", true);
        return "planes/formulario";
    }
    
    // ✏️ Mostrar formulario para EDITAR plan
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Optional<Plan> plan = planRepository.findById(id);
        if (plan.isPresent()) {
            model.addAttribute("plan", plan.get());
            model.addAttribute("esNuevo", false);
            return "planes/formulario";
        }
        return "redirect:/planes?error=plan_no_encontrado";
    }
    
 
 // 💾 GUARDAR NUEVO plan - CORREGIDO
    @PostMapping("/guardar")
    public String guardarPlan( @ModelAttribute Plan plan,
        RedirectAttributes redirectAttributes) {
        try {
            // Validar nombre único
            if (planRepository.existsByNombre(plan.getNombre())) {
                redirectAttributes.addFlashAttribute("error", "Ya existe un plan con el nombre: " + plan.getNombre());
                return "redirect:/planes/nuevo";
            }
            
            // Establecer valores por defecto si son nulos
            if (plan.getAvisoDias() == null) plan.setAvisoDias(7);
            if (plan.getNoshowUmbral() == null) plan.setNoshowUmbral(3);
            if (plan.getBloqueoDias() == null) plan.setBloqueoDias(7);

            planRepository.save(plan);
            redirectAttributes.addFlashAttribute("exito", "Plan creado exitosamente: " + plan.getNombre());
            
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Error: El nombre del plan ya existe");
            return "redirect:/planes/nuevo";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al guardar el plan: " + e.getMessage());
            return "redirect:/planes/nuevo";
        }
        
        return "redirect:/planes";
    }
    // 🔄 ACTUALIZAR plan existente
    @PostMapping("/actualizar/{id}")
    public String actualizarPlan(@PathVariable Integer id,
                                @ModelAttribute Plan planActualizado,
                               RedirectAttributes redirectAttributes) {
        try {
            Optional<Plan> planExistente = planRepository.findById(id);
            
            if (planExistente.isPresent()) {
                Plan plan = planExistente.get();
                
                // Verificar si el nombre cambió y si ya existe
                if (!plan.getNombre().equals(planActualizado.getNombre()) && 
                    planRepository.existsByNombre(planActualizado.getNombre())) {
                    redirectAttributes.addFlashAttribute("error", "Ya existe un plan con el nombre: " + planActualizado.getNombre());
                    return "redirect:/planes/editar/" + id;
                }
                
                // Actualizar todos los campos
                plan.setNombre(planActualizado.getNombre());
                plan.setCategoria(planActualizado.getCategoria());
                plan.setDuracionDias(planActualizado.getDuracionDias());
                plan.setMaxGrupalesMes(planActualizado.getMaxGrupalesMes());
                plan.setMaxPersonalesMes(planActualizado.getMaxPersonalesMes());
                plan.setPrecioSoles(planActualizado.getPrecioSoles());
                plan.setAvisoDias(planActualizado.getAvisoDias());
                plan.setNoshowUmbral(planActualizado.getNoshowUmbral());
                plan.setBloqueoDias(planActualizado.getBloqueoDias());
                
                planRepository.save(plan);
                redirectAttributes.addFlashAttribute("exito", "Plan actualizado exitosamente: " + plan.getNombre());
            } else {
                redirectAttributes.addFlashAttribute("error", "Plan no encontrado");
            }
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar el plan: " + e.getMessage());
            return "redirect:/planes/editar/" + id;
        }
        
        return "redirect:/planes";
    }
    
    // 🗑️ ELIMINAR plan
    @PostMapping("/eliminar/{id}")
    public String eliminarPlan(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            Optional<Plan> plan = planRepository.findById(id);
            if (plan.isPresent()) {
                String nombrePlan = plan.get().getNombre();
                planRepository.delete(plan.get());
                redirectAttributes.addFlashAttribute("exito", "Plan eliminado: " + nombrePlan);
            } else {
                redirectAttributes.addFlashAttribute("error", "Plan no encontrado");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar el plan: " + e.getMessage());
        }
        
        return "redirect:/planes";
    }
    
    // 🔍 BUSCAR planes (AJAX)
    @GetMapping("/buscar")
    @ResponseBody
    public List<Plan> buscarPlanes(@RequestParam String termino) {
        return planRepository.findByNombreContaining(termino);
    }
    
    // 📊 Método para crear planes de ejemplo (opcional)
    @PostMapping("/crear-ejemplos")
    public String crearPlanesEjemplo(RedirectAttributes redirectAttributes) {
        try {
            if (planRepository.count() == 0) {
                crearPlanesDeEjemplo();
                redirectAttributes.addFlashAttribute("exito", "Planes de ejemplo creados exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Ya existen planes en el sistema");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear planes de ejemplo: " + e.getMessage());
        }
        return "redirect:/planes";
    }
    
    // Método privado para crear planes de ejemplo
    private void crearPlanesDeEjemplo() {
        // Plan Básico
        Plan basico = new Plan();
        basico.setNombre("Plan Básico");
        basico.setCategoria("BASICO");
        basico.setDuracionDias(30);
        basico.setMaxGrupalesMes(8);
        basico.setMaxPersonalesMes(2);
        basico.setPrecioSoles(new BigDecimal("80.00"));
        basico.setAvisoDias(7);
        basico.setNoshowUmbral(3);
        basico.setBloqueoDias(7);
        planRepository.save(basico);
        
        // Plan Premium
        Plan premium = new Plan();
        premium.setNombre("Plan Premium");
        premium.setCategoria("PREMIUM");
        premium.setDuracionDias(30);
        premium.setMaxGrupalesMes(12);
        premium.setMaxPersonalesMes(4);
        premium.setPrecioSoles(new BigDecimal("120.00"));
        premium.setAvisoDias(7);
        premium.setNoshowUmbral(3);
        premium.setBloqueoDias(7);
        planRepository.save(premium);
        
        // Plan VIP
        Plan vip = new Plan();
        vip.setNombre("Plan VIP");
        vip.setCategoria("VIP");
        vip.setDuracionDias(30);
        vip.setMaxGrupalesMes(20);
        vip.setMaxPersonalesMes(8);
        vip.setPrecioSoles(new BigDecimal("200.00"));
        vip.setAvisoDias(7);
        vip.setNoshowUmbral(3);
        vip.setBloqueoDias(7);
        planRepository.save(vip);
    }
}
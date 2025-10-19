package pe.fitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.fitness.entity.Plan;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Integer> {
	
	
    
   
    // Buscar por nombre
    Optional<Plan> findByNombre(String nombre);
    
    // Buscar por categoría
    List<Plan> findByCategoria(String categoria);
    
    // Buscar por nombre (búsqueda parcial)
    @Query("SELECT p FROM Plan p WHERE p.nombre LIKE %:nombre%")
    List<Plan> findByNombreContaining(@Param("nombre") String nombre);
    
    // Verificar si existe un plan con el mismo nombre
    boolean existsByNombre(String nombre);
    
    // Buscar planes ordenados por precio
    List<Plan> findAllByOrderByPrecioSolesAsc();
    
    // Buscar por rango de precio
    @Query("SELECT p FROM Plan p WHERE p.precioSoles BETWEEN :precioMin AND :precioMax")
    List<Plan> findByPrecioBetween(@Param("precioMin") BigDecimal precioMin, 
                                   @Param("precioMax") BigDecimal precioMax);
}
package pe.fitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.fitness.entity.Cliente;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    
    // Buscar por email
    Optional<Cliente> findByEmail(String email);
    
    // Buscar por estado
    List<Cliente> findByEstado(String estado);
    
    // Buscar por nombre o apellido (búsqueda parcial)
    @Query("SELECT c FROM Cliente c WHERE c.nombres LIKE %:nombre% OR c.apellidos LIKE %:nombre%")
    List<Cliente> findByNombreContaining(@Param("nombre") String nombre);
    
    // Buscar por documento
    List<Cliente> findByDocNumero(String docNumero);
    
    // Verificar si existe un email (para evitar duplicados)
    boolean existsByEmail(String email);
}
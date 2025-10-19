package pe.fitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.fitness.entity.Entrenador;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Integer> {

}
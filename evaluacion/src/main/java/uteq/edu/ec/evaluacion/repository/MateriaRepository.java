package uteq.edu.ec.evaluacion.repository;

import uteq.edu.ec.evaluacion.entity.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MateriaRepository extends JpaRepository<Materia, Long> {

    Optional<Materia> findByCodigo(String codigo);

}
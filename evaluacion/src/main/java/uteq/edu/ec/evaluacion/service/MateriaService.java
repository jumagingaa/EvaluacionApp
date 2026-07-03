package uteq.edu.ec.evaluacion.service;

import uteq.edu.ec.evaluacion.entity.Materia;
import uteq.edu.ec.evaluacion.repository.MateriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaService {

    private final MateriaRepository materiaRepository;

    public MateriaService(MateriaRepository materiaRepository) {
        this.materiaRepository = materiaRepository;
    }

    public List<Materia> listarActivas() {
        return materiaRepository.findAll()
                .stream()
                .filter(Materia::getActiva)
                .toList();
    }

    public Materia guardar(Materia materia) {
        return materiaRepository.save(materia);
    }

    public Materia buscarPorId(Long id) {
        return materiaRepository.findById(id).orElseThrow();
    }

    public void eliminarLogico(Long id) {
        Materia materia = buscarPorId(id);
        materia.setActiva(false);
        materiaRepository.save(materia);
    }
}
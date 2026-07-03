package uteq.edu.ec.evaluacion.controller;

import jakarta.validation.Valid;
import uteq.edu.ec.evaluacion.entity.Materia;
import uteq.edu.ec.evaluacion.service.MateriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/materias")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("materias", materiaService.listarActivas());
        return "materias/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("materia", new Materia());
        return "materias/formulario";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute Materia materia, BindingResult result) {
        if (result.hasErrors()) {
            return "materias/formulario";
        }
        materiaService.guardar(materia);
        return "redirect:/materias";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("materia", materiaService.buscarPorId(id));
        return "materias/formulario";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @Valid @ModelAttribute Materia materia, BindingResult result) {
        if (result.hasErrors()) {
            return "materias/formulario";
        }
        materia.setActiva(true);
        materiaService.guardar(materia);
        return "redirect:/materias";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        materiaService.eliminarLogico(id);
        return "redirect:/materias";
    }
}
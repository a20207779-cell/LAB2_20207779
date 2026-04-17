package com.example.laboratorio2.controller;

import com.example.laboratorio2.entity.Mascota;
import com.example.laboratorio2.repository.MascotaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/mascota")
public class MascotaController {
    private final MascotaRepository mascotaRepository;

    public MascotaController(MascotaRepository trabajadorRepository) {
        this.mascotaRepository = trabajadorRepository;

    }

    @GetMapping("")
    public String listarMascotas(Model model) {
        model.addAttribute("listaMascotas", mascotaRepository.findAll());
        return "mascotas/lista";
    }



    @GetMapping("/nuevo")
    public String nuevoMascota(Model model) {
        model.addAttribute("mascota", new Mascota());


        return "mascotas/nuevo";
    }

    @PostMapping("/guardar")
    public String guardarMascota(@ModelAttribute("mascota") Mascota mascota,
                                    RedirectAttributes attr) {

        if (MascotaRepository.existsById(mascota.getId())) {
            attr.addFlashAttribute("msg", "Mascota editada exitosamente");
        } else {
            attr.addFlashAttribute("msg", "Mascota creada exitosamente");
        }

        MascotaRepository.save(mascota);
        return "redirect:/mascotas";
    }

    @GetMapping("/editar")
    public String editarTrabajador(@RequestParam("dni") String dni, Model model) {
        Optional<Mascota> optTrabajador = mascotaRepository.findById(dni);
        if (optTrabajador.isPresent()) {
            model.addAttribute("trabajador", optTrabajador.get());

        }
        return "mascotas/nuevo";
    }

    @GetMapping("/borrar")
    public String borrarMascota(@RequestParam("ID") String dni,
                                   RedirectAttributes attr) {
        mascotaRepository.deleteById(dni);
        attr.addFlashAttribute("msg", "Mascota borrada exitosamente");
        return "redirect:/mascotas";
    }



}

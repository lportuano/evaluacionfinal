package com.itsqmet.evaluacionfinal.Controller;

import com.itsqmet.evaluacionfinal.Entity.Instalacion;

import com.itsqmet.evaluacionfinal.Service.InstalacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/instalaciones")
public class InstalacionController {

    @Autowired
    private InstalacionServicio instalacionService;


    @GetMapping
    public String listar(Model model) {
        model.addAttribute("instalaciones", instalacionService.listarInstalaciones());
        return "Instalacion/listainstalaciones";
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("instalacion", new Instalacion());
        return "Instalacion/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("instalacion") Instalacion instalacion) {
        instalacionService.guardarInstalacion(instalacion);
        return "redirect:/instalaciones";
    }

}

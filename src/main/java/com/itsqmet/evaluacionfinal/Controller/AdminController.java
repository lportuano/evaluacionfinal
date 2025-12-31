package com.itsqmet.evaluacionfinal.Controller;

import com.itsqmet.evaluacionfinal.Service.InstalacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class AdminController {

    @Autowired
    private InstalacionServicio instalacionService;

    @GetMapping("/")
    public String index(Model model) {
        var lista = instalacionService.listarInstalaciones();
        model.addAttribute("instalaciones", lista != null ? lista : new ArrayList<>());
        return "index";
    }

    @GetMapping("/admin")
    public String panel() {
        return "Admin/panelAdmin";
    }
}
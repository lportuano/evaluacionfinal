package com.itsqmet.evaluacionfinal.Controller;

import com.itsqmet.evaluacionfinal.Entity.Reserva;
import com.itsqmet.evaluacionfinal.Service.ReservaServicio;
import com.itsqmet.evaluacionfinal.Service.InstalacionServicio;
import com.itsqmet.evaluacionfinal.Service.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaServicio reservaServicio;

    @Autowired
    private InstalacionServicio instalacionServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaServicio.listarReservas());
        return "Reserva/listaReservas";
    }

    @GetMapping("/formulario")
    public String formulario(Model model) {
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("instalaciones", instalacionServicio.listarInstalaciones());

        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());

        return "Reserva/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reserva reserva) {
        reservaServicio.guardarReserva(reserva);
        return "redirect:/reservas";
    }
}
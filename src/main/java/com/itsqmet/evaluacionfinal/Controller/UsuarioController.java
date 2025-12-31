package com.itsqmet.evaluacionfinal.Controller;

import com.itsqmet.evaluacionfinal.Entity.Usuario;

import com.itsqmet.evaluacionfinal.Service.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping("/login")
    public String login() {
        return "Login/login";
    }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "Usuario/formulario";
    }

    @PostMapping("/registro/guardar")
    public String guardar(@ModelAttribute("usuario") Usuario usuario) {
        System.out.println("Datos recibidos: " + usuario.getNombre());
        usuarioServicio.guardarUsuario(usuario);
        return "redirect:/login?success";
    }

    @GetMapping("/usuarios")
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());
        return "Usuario/listaUsuario";
    }
}
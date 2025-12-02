package com.nov25core.login_registro.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.nov25core.login_registro.models.LoginUsuario;
import com.nov25core.login_registro.models.Usuario;
import com.nov25core.login_registro.services.ServicioUsuarios;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class ControladorUsuario {
    
    @Autowired
    private ServicioUsuarios servicioUsuarios;
    
    //Inicio
    @GetMapping("/inicio")
    public String inicio(){
        return "inicio.jsp";
    }

    //Cerrar Sesión
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }

    //Muestra formularios
    @GetMapping("/")
    public String formularios(HttpSession session, Model model) {
        session.invalidate();
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("loginUsuario", new LoginUsuario());
        return "index.jsp";
    }
    
    //Manejo de inicio de sesión
    @PostMapping("/procesa/login")
    public String procesaLogin(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
                            BindingResult validaciones, Model model){
        if (validaciones.hasErrors()) {
                model.addAttribute("usuario", new Usuario());
                return "index.jsp";
        }
        validaciones = this.servicioUsuarios.validarLogin(validaciones, loginUsuario);
        if (validaciones.hasErrors()) {
                model.addAttribute("usuario", new Usuario());
                return "index.jsp";
        }
        return "inicio.jsp";
    }

    //Manejo de registrar usuario
    @PostMapping("/procesa/registro")
    public String procesaRegistro(@Valid @ModelAttribute("usuario") Usuario usuarioRegistro,
                            BindingResult validaciones, Model model){
        validaciones = this.servicioUsuarios.validarRegistro(validaciones, usuarioRegistro);
        if (validaciones.hasErrors()) {
            model.addAttribute("loginUsuario", new LoginUsuario());
            return "index.jsp";
        }

        Usuario usuario = this.servicioUsuarios.crearUsuario(usuarioRegistro);
        usuario.setPassword("");
        return "redirect:/inicio";
    }

}

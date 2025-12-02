package com.nov25core.login_registro.services;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.nov25core.login_registro.models.LoginUsuario;
import com.nov25core.login_registro.models.Usuario;
import com.nov25core.login_registro.repositories.RepositorioUsuario;

@Service
public class ServicioUsuarios {
    @Autowired
    private RepositorioUsuario repositorioUsuario;

    //Obtener usuario por nombre de usuario
    public Usuario obtenerUsuarioPorNombreUsuario(String nombreUsuario){
        return this.repositorioUsuario.findByNombreUsuario(nombreUsuario).orElse(null);
    }

    //Crear usuario
    public Usuario crearUsuario(Usuario usuario){
        //Encriptar contraseña
        String newPassword = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());
        usuario.setPassword(newPassword);
        return this.repositorioUsuario.save(usuario);
    }

    //Validar campo confirmarPassword
    public BindingResult validarRegistro(BindingResult validaciones, Usuario usuario){
        //Valida si nombre usuario ya existe
        if (repositorioUsuario.existsByNombreUsuario(usuario.getNombreUsuario())) {
            validaciones.rejectValue("nombreUsuario", "usuarioRepetido", "El nombre de usuario ya está en uso.");
        }
        
        //Si no son iguales
        if (!usuario.getPassword().equals(usuario.getConfirmacionPassword())) {
            validaciones.rejectValue("confirmacionPassword", "passwordNoCoincide", "Las contraseñas no coinciden.");
        }
        return validaciones;
    }

    //Validar login
    public BindingResult validarLogin(BindingResult validaciones, LoginUsuario loginUsuario){
        Usuario usuarioDB = this.obtenerUsuarioPorNombreUsuario(loginUsuario.getNombreUsuario());
        if (usuarioDB == null) {
            validaciones.rejectValue("nombreUsuario", "usuarioNoExiste", "El usuario no existe.");
            return validaciones;
        }
        
        if (!BCrypt.checkpw(loginUsuario.getPassword(), usuarioDB.getPassword())) {
            validaciones.rejectValue("password", "passwordIncorrecta", "Contraseña incorrecta.");
        }
        return validaciones;
    }
}

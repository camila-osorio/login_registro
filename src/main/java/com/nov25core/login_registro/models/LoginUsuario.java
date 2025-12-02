package com.nov25core.login_registro.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginUsuario {
    
    @NotBlank(message = "Este campo es obligatorio.")
    @Size(min = 3,max = 15, message = "El usuario debe contener entre 3 y 15 caracteres.")
    private String nombreUsuario;

    @NotBlank(message = "Este campo es obligatorio.")
    @Size(min = 8, message = "La contraseña debe contener al menos 8 caracteres.")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", message = "La contraseña necesita incluir al menos un número, una letra minúscula y una letra mayúscula.")
    private String password;

    public LoginUsuario() {
    }

    //Getters y Setteres

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "LoginUsuario [nombreUsuario=" + nombreUsuario + ", password=" + password + "]";
    }
}

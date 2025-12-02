package com.nov25core.login_registro.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nov25core.login_registro.models.Usuario;

@Repository
public interface RepositorioUsuario extends CrudRepository<Usuario, Long>{
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);

    //Devuelve si existe usuario con ese nombre
    boolean existsByNombreUsuario(String nombreUsuario);

}

package com.java.repositories.UsuarioSalud;

import com.java.entities.UsuarioSalud;
import java.util.List;

public interface UsuarioSaludRepository {
    UsuarioSalud crear(UsuarioSalud usuario);
    UsuarioSalud obtenerPorId(Long id);
    List<UsuarioSalud> listarTodos();
    UsuarioSalud buscarPorNumeroUsuario(String numeroUsuario);
    UsuarioSalud actualizar(UsuarioSalud usuario);
    void eliminar(Long id);
}

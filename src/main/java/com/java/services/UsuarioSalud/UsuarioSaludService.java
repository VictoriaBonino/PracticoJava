package com.java.services.UsuarioSalud;

import com.java.entities.UsuarioSalud;
import java.util.List;

public interface UsuarioSaludService {
    UsuarioSalud crear(UsuarioSalud usuario);
    UsuarioSalud obtener(Long id);
    List<UsuarioSalud> listar();
    UsuarioSalud buscarPorNumeroUsuario(String numero);
    UsuarioSalud actualizar(UsuarioSalud usuario);
    void eliminar(Long id);
}

package com.java.services.UsuarioSalud;

import com.java.entities.UsuarioSalud;
import com.java.repositories.UsuarioSalud.UsuarioSaludRepositoryLocal;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.time.LocalDate;
import java.util.List;

@Stateless
public class UsuarioSaludServiceBean
        implements UsuarioSaludServiceLocal, UsuarioSaludServiceRemote {

    @EJB
    private UsuarioSaludRepositoryLocal repo;

    @Override
    public UsuarioSalud crear(UsuarioSalud usuario) {
        validar(usuario, true);
        return repo.crear(usuario);
    }

    @Override
    public UsuarioSalud obtener(Long id) {
        return repo.obtenerPorId(id);
    }

    @Override
    public List<UsuarioSalud> listar() {
        return repo.listarTodos();
    }

    @Override
    public UsuarioSalud buscarPorNumeroUsuario(String numero) {
        return repo.buscarPorNumeroUsuario(numero);
    }

    @Override
    public UsuarioSalud actualizar(UsuarioSalud usuario) {
        validar(usuario, false);
        return repo.actualizar(usuario);
    }

    @Override
    public void eliminar(Long id) {
        repo.eliminar(id);
    }

    private void validar(UsuarioSalud usuario, boolean esAlta) {
        if (usuario == null) {
            throw new RuntimeException("El usuario de salud es requerido.");
        }
        if (usuario.getNumeroUsuario() == null || usuario.getNumeroUsuario().trim().isEmpty()) {
            throw new RuntimeException("El número de usuario es obligatorio.");
        }
        if (usuario.getFechaAlta() != null && usuario.getFechaAlta().isAfter(LocalDate.now())) {
            throw new RuntimeException("La fecha de alta no puede ser posterior.");
        }

        UsuarioSalud existente = repo.buscarPorNumeroUsuario(usuario.getNumeroUsuario());
        if (existente != null && (esAlta || !existente.getNumeroUsuario().equals(usuario.getNumeroUsuario()))) {
            throw new RuntimeException("Ya existe un usuario con ese número.");
        }
    }
}

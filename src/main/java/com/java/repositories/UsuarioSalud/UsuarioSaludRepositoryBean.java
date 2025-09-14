package com.java.repositories.UsuarioSalud;

import com.java.entities.UsuarioSalud;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class UsuarioSaludRepositoryBean
        implements UsuarioSaludRepositoryLocal, UsuarioSaludRepositoryRemote {

    @PersistenceContext
    private EntityManager em;

    @Override
    public UsuarioSalud crear(UsuarioSalud usuario) {
        em.persist(usuario);
        return usuario;
    }

    @Override
    public UsuarioSalud obtenerPorId(Long id) {
        return em.find(UsuarioSalud.class, id);
    }

    @Override
    public List<UsuarioSalud> listarTodos() {
        return em.createQuery("SELECT u FROM UsuarioSalud u ORDER BY u.id", UsuarioSalud.class)
                 .getResultList();
    }

    @Override
    public UsuarioSalud buscarPorNumeroUsuario(String numeroUsuario) {
        List<UsuarioSalud> list = em.createQuery(
                "SELECT u FROM UsuarioSalud u WHERE u.numeroUsuario = :num",
                UsuarioSalud.class)
            .setParameter("num", numeroUsuario)
            .setMaxResults(1)
            .getResultList();

        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public UsuarioSalud actualizar(UsuarioSalud usuario) {
        return em.merge(usuario);
    }

    @Override
    public void eliminar(Long id) {
        UsuarioSalud usuario = obtenerPorId(id);
        if (usuario != null) {
            em.remove(usuario);
        }
    }
}

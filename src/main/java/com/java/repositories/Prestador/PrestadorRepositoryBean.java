package com.java.repositories.Prestador;

import com.java.entities.PrestadorSalud;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDate;
import java.util.List;

@Stateless
public class PrestadorRepositoryBean
        implements PrestadorRepositoryLocal, PrestadorRepositoryRemote {

    @PersistenceContext
    private EntityManager em;

    @Override
    public PrestadorSalud crear(PrestadorSalud prestador) {
        em.persist(prestador);
        return prestador;
    }

    @Override
    public PrestadorSalud obtenerPorId(Long id) {
        return em.find(PrestadorSalud.class, id);
    }

    @Override
    public List<PrestadorSalud> listarTodos() {
        return em.createQuery("SELECT p FROM PrestadorSalud p ORDER BY p.id", PrestadorSalud.class)
                .getResultList();
    }

    @Override
    public List<PrestadorSalud> buscarPorFechaHabilitacion(LocalDate fecha) {
        return em.createQuery(
                "SELECT p FROM PrestadorSalud p WHERE p.fechaHabilitacion = :fecha ORDER BY p.id",
                PrestadorSalud.class)
                .setParameter("fecha", fecha)
                .getResultList();
    }
}

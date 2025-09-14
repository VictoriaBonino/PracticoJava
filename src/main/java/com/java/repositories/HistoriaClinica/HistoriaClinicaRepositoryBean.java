package com.java.repositories.HistoriaClinica;

import com.java.entities.HistoriaClinica;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class HistoriaClinicaRepositoryBean
        implements HistoriaClinicaRepositoryLocal, HistoriaClinicaRepositoryRemote {

    @PersistenceContext
    private EntityManager em;

    @Override
    public HistoriaClinica crear(HistoriaClinica historia) {
        em.persist(historia);
        return historia;
    }

    @Override
    public HistoriaClinica obtenerPorId(Long id) {
        return em.find(HistoriaClinica.class, id);
    }

    @Override
    public List<HistoriaClinica> listarTodos() {
        return em.createQuery("SELECT h FROM HistoriaClinica h ORDER BY h.fechaApertura DESC", HistoriaClinica.class)
                .getResultList();
    }

    @Override
    public List<HistoriaClinica> buscarPorPaciente(String paciente) {
        return em.createQuery(
                    "SELECT h FROM HistoriaClinica h WHERE LOWER(h.paciente) LIKE LOWER(:q) ORDER BY h.fechaApertura DESC",
                    HistoriaClinica.class)
                .setParameter("q", "%" + (paciente == null ? "" : paciente.trim()) + "%")
                .getResultList();
    }
}

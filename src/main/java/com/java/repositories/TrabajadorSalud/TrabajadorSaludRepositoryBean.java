package com.java.repositories.TrabajadorSalud;

import java.util.List;

import com.java.entities.TrabajadorSalud;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class TrabajadorSaludRepositoryBean implements TrabajadorSaludRepositoryLocal, TrabajadorSaludRepositoryRemote {
    
    @PersistenceContext
    private EntityManager em;

    @Override
    public void agregarTrabajador(TrabajadorSalud trabajador) {
        em.persist(trabajador);
    }

    @Override
    public List<TrabajadorSalud> listar() {
        return em.createQuery("SELECT t FROM TrabajadorSalud t", TrabajadorSalud.class).getResultList();
    }

    @Override
    public TrabajadorSalud buscarPorDocumento(String documento) {
        return em.createQuery("SELECT t FROM TrabajadorSalud t WHERE t.documento = :doc", TrabajadorSalud.class)
                 .setParameter("doc", documento)
                 .getResultStream()
                 .findFirst()
                 .orElse(null);
    }   

    public List<TrabajadorSalud> listarPorDocumento(String documento) {
        return em.createQuery("SELECT t FROM TrabajadorSalud t WHERE t.documento LIKE :doc", TrabajadorSalud.class)
                .setParameter("doc", "%" + documento + "%")
                .getResultList();
    }

    
}

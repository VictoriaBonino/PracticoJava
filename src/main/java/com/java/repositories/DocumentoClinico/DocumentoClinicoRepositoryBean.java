package com.java.repositories.DocumentoClinico;

import com.java.entities.DocumentoClinico;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class DocumentoClinicoRepositoryBean
        implements DocumentoClinicoRepositoryLocal, DocumentoClinicoRepositoryRemote {

    @PersistenceContext
    private EntityManager em;

    @Override
    public DocumentoClinico crear(DocumentoClinico doc) {
        em.persist(doc);
        return doc;
    }

    @Override
    public DocumentoClinico obtenerPorId(Long id) {
        return em.find(DocumentoClinico.class, id);
    }

    @Override
    public List<DocumentoClinico> listarTodos() {
        return em.createQuery("SELECT d FROM DocumentoClinico d ORDER BY d.fecha DESC", DocumentoClinico.class)
                .getResultList();
    }

    @Override
    public List<DocumentoClinico> buscarPorTitulo(String titulo) {
        return em.createQuery(
                    "SELECT d FROM DocumentoClinico d WHERE LOWER(d.titulo) LIKE LOWER(:q) ORDER BY d.fecha DESC",
                    DocumentoClinico.class)
                .setParameter("q", "%" + (titulo == null ? "" : titulo.trim()) + "%")
                .getResultList();
    }
}

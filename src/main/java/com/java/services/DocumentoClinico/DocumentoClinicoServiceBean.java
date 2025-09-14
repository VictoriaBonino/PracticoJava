package com.java.services.DocumentoClinico;

import com.java.entities.DocumentoClinico;
import com.java.repositories.DocumentoClinico.DocumentoClinicoRepositoryLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless(name = "DocumentoClinicoServiceBean")
public class DocumentoClinicoServiceBean implements DocumentoClinicoService {

    @EJB(beanName = "DocumentoClinicoRepositoryBean")
    private DocumentoClinicoRepositoryLocal repo;

    @Override
    public DocumentoClinico crear(DocumentoClinico d) {
        return repo.crear(d);
    }

    @Override
    public DocumentoClinico obtener(Long id) {
        return repo.obtenerPorId(id);
    }

    @Override
    public List<DocumentoClinico> listar() {
        return repo.listarTodos();
    }

    @Override
    public List<DocumentoClinico> buscarPorTitulo(String q) {
        return repo.buscarPorTitulo(q);
    }
}

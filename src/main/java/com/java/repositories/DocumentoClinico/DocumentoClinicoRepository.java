package com.java.repositories.DocumentoClinico;

import com.java.entities.DocumentoClinico;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface DocumentoClinicoRepository {
    DocumentoClinico crear(DocumentoClinico d);
    DocumentoClinico obtenerPorId(Long id);
    List<DocumentoClinico> listarTodos();
    List<DocumentoClinico> buscarPorTitulo(String q);
}

package com.java.services.DocumentoClinico;

import com.java.entities.DocumentoClinico;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface DocumentoClinicoServiceLocal {
    DocumentoClinico crear(DocumentoClinico doc);
    DocumentoClinico obtener(Long id);
    List<DocumentoClinico> listar();
    List<DocumentoClinico> buscarPorTitulo(String q);
}

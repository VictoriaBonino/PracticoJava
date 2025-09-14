package com.java.jsf;

import com.java.entities.DocumentoClinico;
import com.java.services.DocumentoClinico.DocumentoClinicoServiceLocal;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("documentoClinicoBean")
@ViewScoped
public class DocumentoClinicoBean implements Serializable {
    private static final long serialVersionUID = 1L;

    
    @EJB(lookup = "java:module/DocumentoClinicoServiceBean!com.java.services.DocumentoClinico.DocumentoClinicoServiceLocal")
    private DocumentoClinicoServiceLocal service;

    private List<DocumentoClinico> documentos;
    private DocumentoClinico nuevo;
    private String filtroTitulo;

    @PostConstruct
    public void init() {
        nuevo = new DocumentoClinico();
        recargar();
    }

    public void recargar() { documentos = service.listar(); }
    public String crear() {
        service.crear(nuevo);
        nuevo = new DocumentoClinico();
        return "/jsf/DocumentoClinico/listarDocumentos.xhtml?faces-redirect=true";
    }

    // getters/setters
    public List<DocumentoClinico> getDocumentos(){ return documentos; }
    public DocumentoClinico getNuevo(){ return nuevo; }
    public void setNuevo(DocumentoClinico n){ this.nuevo = n; }
    public String getFiltroTitulo(){ return filtroTitulo; }
    public void setFiltroTitulo(String f){ this.filtroTitulo = f; }
}

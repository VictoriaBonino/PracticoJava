package com.java.jsf;

import com.java.entities.TrabajadorSalud;
import com.java.services.TrabajadorSalud.TrabajadorSaludServiceLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import jakarta.annotation.PostConstruct;

@Named("trabajadorSaludBean")
@ViewScoped
public class TrabajadorSaludBean implements Serializable {
    @EJB
    private TrabajadorSaludServiceLocal service;

    private List<TrabajadorSalud> trabajadores;
    private TrabajadorSalud nuevo;
    private String filtroDocumento;

    @PostConstruct
    public void init() {
        nuevo = new TrabajadorSalud();
        recargar();
    }

    public void recargar() {
        trabajadores = service.obtenerTodos();
    }

    public void buscar() {
        if (filtroDocumento == null || filtroDocumento.isBlank()) recargar();
        else trabajadores = service.listarPorDocumento(filtroDocumento.trim());
    }

    public String crear() {
        try {
            service.registrar(nuevo);
        } catch (Exception e) {
            // Manejo de error
        }
        nuevo = new TrabajadorSalud();
        return "/jsf/TrabajadorSalud/listarTrabajadores.xhtml?faces-redirect=true";
    }

    // getters/setters
    public List<TrabajadorSalud> getTrabajadores() { return trabajadores; }
    public TrabajadorSalud getNuevo() { return nuevo; }
    public void setNuevo(TrabajadorSalud n) { this.nuevo = n; }
    public String getFiltroDocumento() { return filtroDocumento; }
    public void setFiltroDocumento(String f) { this.filtroDocumento = f; }
}

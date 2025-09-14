package com.java.jsf;

import com.java.entities.PrestadorSalud;
import com.java.services.Prestador.PrestadorServiceLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.time.LocalDate;
import jakarta.annotation.PostConstruct;

@Named("prestadorSaludBean")
@ViewScoped
public class PrestadorSaludBean implements Serializable {
    @EJB
    private PrestadorServiceLocal service;

    private List<PrestadorSalud> prestadores;
    private PrestadorSalud nuevo;
    private LocalDate filtroFecha;

    @PostConstruct
    public void init() {
        nuevo = new PrestadorSalud();
        recargar();
    }

    public void recargar() {
        prestadores = service.listar();
    }

    public void buscar() {
        if (filtroFecha == null) recargar();
        else prestadores = service.buscarPorFechaHabilitacion(filtroFecha);
    }

    public String crear() {
        service.crear(nuevo);
        nuevo = new PrestadorSalud();
        return "/jsf/Prestador/listarPrestadores.xhtml?faces-redirect=true";
    }

    // getters/setters
    public List<PrestadorSalud> getPrestadores() { return prestadores; }
    public PrestadorSalud getNuevo() { return nuevo; }
    public void setNuevo(PrestadorSalud n) { this.nuevo = n; }
    public LocalDate getFiltroFecha() { return filtroFecha; }
    public void setFiltroFecha(LocalDate f) { this.filtroFecha = f; }
}

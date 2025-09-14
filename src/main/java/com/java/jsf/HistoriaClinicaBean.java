package com.java.jsf;

import com.java.entities.HistoriaClinica;
import com.java.services.HistoriaClinica.HistoriaClinicaServiceLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import jakarta.annotation.PostConstruct;

@Named("historiaClinicaBean")
@ViewScoped
public class HistoriaClinicaBean implements Serializable {
    @EJB(lookup = "java:module/HistoriaClinicaServiceBean!com.java.services.HistoriaClinica.HistoriaClinicaServiceLocal")
    private HistoriaClinicaServiceLocal service;

    private List<HistoriaClinica> historias;
    private HistoriaClinica nuevo;
    private String filtroPaciente;

    @PostConstruct
    public void init() {
        nuevo = new HistoriaClinica();
        recargar();
    }

    public void recargar() {
        historias = service.listar();
    }

    public void buscar() {
        if (filtroPaciente == null || filtroPaciente.isBlank()) recargar();
        else historias = service.buscarPorPaciente(filtroPaciente.trim());
    }

    public String crear() {
        service.crear(nuevo);
        nuevo = new HistoriaClinica();
        return "/jsf/HistoriaClinica/listarHistorias.xhtml?faces-redirect=true";
    }

    // getters/setters
    public List<HistoriaClinica> getHistorias() { return historias; }
    public HistoriaClinica getNuevo() { return nuevo; }
    public void setNuevo(HistoriaClinica n) { this.nuevo = n; }
    public String getFiltroPaciente() { return filtroPaciente; }
    public void setFiltroPaciente(String f) { this.filtroPaciente = f; }
}

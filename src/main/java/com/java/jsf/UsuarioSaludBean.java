package com.java.jsf;

import com.java.entities.UsuarioSalud;
import com.java.entities.EstadoUsuarioSalud;
import com.java.services.UsuarioSalud.UsuarioSaludServiceLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import jakarta.annotation.PostConstruct;

@Named("usuarioSaludBean")
@ViewScoped
public class UsuarioSaludBean implements Serializable {
    @EJB
    private UsuarioSaludServiceLocal service;

    private List<UsuarioSalud> usuarios;
    private UsuarioSalud nuevo;
    private String filtroNumero;

    @PostConstruct
    public void init() {
        nuevo = new UsuarioSalud();
        recargar();
    }

    public void recargar() {
        usuarios = service.listar();
    }

    public void buscar() {
        if (filtroNumero == null || filtroNumero.isBlank()) recargar();
        else {
            UsuarioSalud u = service.buscarPorNumeroUsuario(filtroNumero.trim());
            usuarios = (u != null) ? List.of(u) : List.of();
        }
    }

    public String crear() {
        service.crear(nuevo);
        nuevo = new UsuarioSalud();
        return "/jsf/UsuarioSalud/listarUsuarios.xhtml?faces-redirect=true";
    }

    // getters/setters
    public List<UsuarioSalud> getUsuarios() { return usuarios; }
    public UsuarioSalud getNuevo() { return nuevo; }
    public void setNuevo(UsuarioSalud n) { this.nuevo = n; }
    public String getFiltroNumero() { return filtroNumero; }
    public void setFiltroNumero(String f) { this.filtroNumero = f; }
    public EstadoUsuarioSalud[] getEstados() { return EstadoUsuarioSalud.values(); }
}
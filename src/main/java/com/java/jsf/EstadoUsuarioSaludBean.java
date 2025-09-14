package com.java.jsf;

import com.java.entities.EstadoUsuarioSalud;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class EstadoUsuarioSaludBean implements Serializable {
    private List<EstadoUsuarioSalud> estados = new ArrayList<>();
    

    public List<EstadoUsuarioSalud> getEstados() {
        return estados;
    }

    
    public EstadoUsuarioSalud[] getValoresEnum() {
        return EstadoUsuarioSalud.values();
    }
}

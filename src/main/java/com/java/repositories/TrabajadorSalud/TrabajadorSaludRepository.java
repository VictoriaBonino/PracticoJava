package com.java.repositories.TrabajadorSalud;

import java.util.List;
import com.java.entities.TrabajadorSalud;

public interface TrabajadorSaludRepository {
    void agregarTrabajador(TrabajadorSalud trabajador);
    List<TrabajadorSalud> listar();
    TrabajadorSalud buscarPorDocumento(String documento);
    List<TrabajadorSalud> listarPorDocumento(String documento);
}
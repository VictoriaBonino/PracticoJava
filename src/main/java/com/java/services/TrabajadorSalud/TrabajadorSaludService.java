package com.java.services.TrabajadorSalud;

import java.util.List;

import com.java.entities.TrabajadorSalud;

import jakarta.ejb.Local;

@Local
public interface TrabajadorSaludService {
    void registrar(TrabajadorSalud trabajador) throws Exception;
    List<TrabajadorSalud> obtenerTodos();
    TrabajadorSalud obtenerPorDocumento(String documento);
    List<TrabajadorSalud> listarPorDocumento(String documento);
}
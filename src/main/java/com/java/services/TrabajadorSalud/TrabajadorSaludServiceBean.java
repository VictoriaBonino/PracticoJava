package com.java.services.TrabajadorSalud;

import java.util.List;

import com.java.entities.TrabajadorSalud;
import com.java.repositories.TrabajadorSalud.TrabajadorSaludRepositoryLocal;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

@Stateless
public class TrabajadorSaludServiceBean implements TrabajadorSaludService {

    @EJB
    private TrabajadorSaludRepositoryLocal repo;

    @Override
    public void registrar(TrabajadorSalud trabajador) throws Exception {
        // Regla de negocio: no puede haber dos trabajadores con mismo documento
        if (repo.buscarPorDocumento(trabajador.getDocumento()) != null) {
            throw new Exception("Ya existe un trabajador con ese documento");
        }
        repo.agregarTrabajador(trabajador);
    }

    @Override
    public List<TrabajadorSalud> obtenerTodos() {
        return repo.listar();
    }

    @Override
    public TrabajadorSalud obtenerPorDocumento(String documento) {
        return repo.buscarPorDocumento(documento);
    }

    @Override
    public List<TrabajadorSalud> listarPorDocumento(String documento) {
        return repo.listarPorDocumento(documento);
    }
}

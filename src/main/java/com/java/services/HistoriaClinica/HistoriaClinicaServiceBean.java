package com.java.services.HistoriaClinica;

import com.java.entities.HistoriaClinica;
import com.java.repositories.HistoriaClinica.HistoriaClinicaRepositoryLocal;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class HistoriaClinicaServiceBean
        implements HistoriaClinicaServiceLocal, HistoriaClinicaServiceRemote {

    @EJB
    private HistoriaClinicaRepositoryLocal repo;

    @Override
    public HistoriaClinica crear(HistoriaClinica historia) {
        // Agregar reglas de negocio si es necesario
        return repo.crear(historia);
    }

    @Override
    public HistoriaClinica obtener(Long id) {
        return repo.obtenerPorId(id);
    }

    @Override
    public List<HistoriaClinica> listar() {
        return repo.listarTodos();
    }

    @Override
    public List<HistoriaClinica> buscarPorPaciente(String q) {
        return repo.buscarPorPaciente(q);
    }
}

package com.java.services.Prestador;

import com.java.entities.PrestadorSalud;
import com.java.repositories.Prestador.PrestadorRepositoryLocal;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.time.LocalDate;
import java.util.List;

@Stateless
public class PrestadorServiceBean
        implements PrestadorServiceLocal, PrestadorServiceRemote {

    @EJB
    private PrestadorRepositoryLocal repo;

    @Override
    public PrestadorSalud crear(PrestadorSalud prestador) {
        // Regla de negocio: no permitir numeroRegistro duplicado
        List<PrestadorSalud> existentes = repo.listarTodos();
        for (PrestadorSalud p : existentes) {
            if (p.getNumeroRegistro().equals(prestador.getNumeroRegistro())) {
                throw new RuntimeException("El número de registro ya existe");
            }
        }
        return repo.crear(prestador);
    }

    @Override
    public PrestadorSalud obtener(Long id) {
        return repo.obtenerPorId(id);
    }

    @Override
    public List<PrestadorSalud> listar() {
        return repo.listarTodos();
    }

    @Override
    public List<PrestadorSalud> buscarPorFechaHabilitacion(LocalDate fecha) {
        return repo.buscarPorFechaHabilitacion(fecha);
    }
}

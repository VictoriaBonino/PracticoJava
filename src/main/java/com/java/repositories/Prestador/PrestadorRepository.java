package com.java.repositories.Prestador;

import com.java.entities.PrestadorSalud;
import java.time.LocalDate;
import java.util.List;

public interface PrestadorRepository {
    PrestadorSalud crear(PrestadorSalud prestador);
    PrestadorSalud obtenerPorId(Long id);
    List<PrestadorSalud> listarTodos();
    List<PrestadorSalud> buscarPorFechaHabilitacion(LocalDate fecha);
}
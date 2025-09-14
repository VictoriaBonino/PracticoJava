package com.java.services.Prestador;

import com.java.entities.PrestadorSalud;
import java.time.LocalDate;
import java.util.List;

public interface PrestadorService {
    PrestadorSalud crear(PrestadorSalud prestador);
    PrestadorSalud obtener(Long id);
    List<PrestadorSalud> listar();
    List<PrestadorSalud> buscarPorFechaHabilitacion(LocalDate fecha);
}
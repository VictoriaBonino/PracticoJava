package com.java.repositories.HistoriaClinica;

import com.java.entities.HistoriaClinica;
import java.util.List;

public interface HistoriaClinicaRepository {
    HistoriaClinica crear(HistoriaClinica historia);
    HistoriaClinica obtenerPorId(Long id);
    List<HistoriaClinica> listarTodos();
    List<HistoriaClinica> buscarPorPaciente(String paciente);
}

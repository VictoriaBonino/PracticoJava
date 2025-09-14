package com.java.services.HistoriaClinica;

import com.java.entities.HistoriaClinica;
import java.util.List;

public interface HistoriaClinicaService {
    HistoriaClinica crear(HistoriaClinica historia);
    HistoriaClinica obtener(Long id);
    List<HistoriaClinica> listar();
    List<HistoriaClinica> buscarPorPaciente(String q);
}

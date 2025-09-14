package com.java.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "historia_clinica")
public class HistoriaClinica implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String paciente; 

    @NotNull
    @PastOrPresent
    private LocalDate fechaApertura;

    @NotNull
    @PastOrPresent
    private LocalDate fechaUltimaActualizacion;

    // --- Relaciones ---
    // Lista de documentos clínicos asociados (unidireccional)
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "historia_id") // crea la columna historia_id en DocumentoClinico
    private List<com.java.entities.DocumentoClinico> documentos = new ArrayList<>();

    // --- Getters y Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public LocalDate getFechaUltimaActualizacion() {
        return fechaUltimaActualizacion;
    }

    public void setFechaUltimaActualizacion(LocalDate fechaUltimaActualizacion) {
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
    }

    public List<DocumentoClinico> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<DocumentoClinico> documentos) {
        this.documentos = documentos;
    }

    public void addDocumento(DocumentoClinico doc) {
        documentos.add(doc);
      //  doc.setHistoria(this);
    }

    public void removeDocumento(DocumentoClinico doc) {
        documentos.remove(doc);
       // doc.setHistoria(null);
    }
}

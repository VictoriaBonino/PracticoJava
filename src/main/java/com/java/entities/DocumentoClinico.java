package com.java.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "documento_clinico")
public class DocumentoClinico implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    private String titulo;

    @NotBlank
    @Size(max = 2000)
    private String descripcion;

    @NotNull
    @PastOrPresent
    private LocalDate fecha;

    // --- Relaciones (comentadas temporalmente) ---

    // Documento asociado a una Historia Clinica
    // @ManyToOne(fetch = FetchType.LAZY, optional = true)
    // @JoinColumn(name = "historia_id")
    // private HistoriaClinica historia;

    // Documento custodiado por un Prestador de Salud
    // @ManyToOne(fetch = FetchType.LAZY, optional = true)
    // @JoinColumn(name = "prestador_id")
    // private PrestadorSalud prestador;

    // Documento suscripto por un Trabajador de la Salud
    // @ManyToOne(fetch = FetchType.LAZY, optional = true)
    // @JoinColumn(name = "trabajador_id")
    // private TrabajadorDeLaSalud trabajador;

    // --- getters/setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    // public HistoriaClinica getHistoria() { return historia; }
    // public void setHistoria(HistoriaClinica historia) { this.historia = historia; }

    // public PrestadorSalud getPrestador() { return prestador; }
    // public void setPrestador(PrestadorSalud prestador) { this.prestador = prestador; }

    // public TrabajadorDeLaSalud getTrabajador() { return trabajador; }
    // public void setTrabajador(TrabajadorDeLaSalud trabajador) { this.trabajador = trabajador; }
}

// AGREGAR EN LAS DISTINTAS ENTIDADES
// // En HistoriaClinica
// @OneToMany(mappedBy = "historia")
// private List<DocumentoClinico> documentos = new ArrayList<>();

// // En Prestador
// @OneToMany(mappedBy = "prestador")
// private List<DocumentoClinico> documentos = new ArrayList<>();

// // En TrabajadorDeLaSalud
// @OneToMany(mappedBy = "trabajador")
// private List<DocumentoClinico> documentos = new ArrayList<>();


package com.java.entities;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "usuario_salud")
public class UsuarioSalud{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "numero_usuario", nullable = false, unique = true, length = 50)
    private String numeroUsuario;

    @Column(name = "fecha_alta", nullable = false)
    private LocalDate fechaAlta = LocalDate.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoUsuarioSalud estado = EstadoUsuarioSalud.ACTIVO;

    @Column(name = "observaciones", length = 500)
    private String observaciones;

    // --- Relaciones ---

    /* 
    // Cada Usuario de Salud tiene 1 Historia Clínica (que contiene 1..* Documentos)
    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "historia_clinica_id", nullable = false, unique = true)
    private HistoriaClinica historiaClinica;

    // Un Usuario puede estar afiliado a varios Prestadores (con vigencia)
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AfiliacionPrestador> afiliaciones = new HashSet<>();

    // Un Usuario se atendió en uno o más Prestadores y fue atendido por uno o más Trabajadores
    // (modelado mediante la entidad Atencion: usuario + prestador + trabajador + fecha, etc.)
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Atencion> atenciones = new HashSet<>();
*/
    // --- Getters / Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroUsuario() {
        return numeroUsuario;
    }

    public void setNumeroUsuario(String numeroUsuario) {
        this.numeroUsuario = numeroUsuario;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public EstadoUsuarioSalud getEstado() {
        return estado;
    }

    public void setEstado(EstadoUsuarioSalud estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
/* 
    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }

    public Set<AfiliacionPrestador> getAfiliaciones() {
        return afiliaciones;
    }

    public void setAfiliaciones(Set<AfiliacionPrestador> afiliaciones) {
        this.afiliaciones = afiliaciones;
    }

    public Set<Atencion> getAtenciones() {
        return atenciones;
    }

    public void setAtenciones(Set<Atencion> atenciones) {
        this.atenciones = atenciones;
    }*/
}

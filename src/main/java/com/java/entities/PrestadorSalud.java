package com.java.entities;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.io.Serializable;

@Entity
@Table(name = "prestadores_salud")
public class PrestadorSalud implements Serializable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 3, max = 120)
    @Column(name = "razon_social")
    private String razonSocial; // Nombre oficial

    @NotNull
    @Column(unique = true, name = "numero_registro")
    private Long numeroRegistro; // Identificador fiscal

    @NotNull
    @PastOrPresent
    @Column(name = "fecha_habilitacion")
    private LocalDate fechaHabilitacion; // Fecha de habilitación

     // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

   public Long getNumeroRegistro() { return numeroRegistro; }
    public void setNumeroRegistro(Long numeroRegistro) { this.numeroRegistro = numeroRegistro; }

    public LocalDate getFechaHabilitacion() { return fechaHabilitacion; }
    public void setFechaHabilitacion(LocalDate fechaHabilitacion) { this.fechaHabilitacion = fechaHabilitacion; }

}

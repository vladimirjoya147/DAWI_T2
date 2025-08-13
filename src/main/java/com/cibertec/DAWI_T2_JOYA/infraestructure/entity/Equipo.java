package com.cibertec.DAWI_T2_JOYA.infraestructure.entity;

import com.cibertec.DAWI_T2_JOYA.Enum.Estado;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "equipo")
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nom_equipo")
    private String nombre;
    @Column(name = "tipo_equipo")
    private String tipo;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private Estado estado;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}

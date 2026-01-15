package com.caleb.producto_categoria.entities;

import jakarta.persistence.*;

@Entity(name="roles")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idRol;

    @Column(nullable = false,length = 100)
    private String nameRol;

    public Rol() {
    }

    public Rol(Long idRol, String nameRol) {
        this.idRol = idRol;
        this.nameRol = nameRol;
    }

    public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    public String getNameRol() {
        return nameRol;
    }

    public void setNameRol(String nameRol) {
        this.nameRol = nameRol;
    }
}

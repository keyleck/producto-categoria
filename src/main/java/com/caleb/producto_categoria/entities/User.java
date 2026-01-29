package com.caleb.producto_categoria.entities;

import com.caleb.producto_categoria.validation.ExistsByUsername;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idUser;

    @Column(nullable = false, length = 100, unique = true)
    @ExistsByUsername
    @NotBlank
    private String username;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false,length = 100)
    private String password;

    @ManyToMany
    @JoinTable(name="users_roles",
    joinColumns = @JoinColumn(name="id_user"),
    inverseJoinColumns = @JoinColumn(name="id_rol"))
    private List<Rol> roles;

    @Transient
    private boolean admin;

    private boolean enable;

    @PrePersist
    public void Prepersist(){
        enable = true;
    }

    public User() {
        roles = new ArrayList<>();
    }

    public User(Long idUser, String username, List<Rol> roles, boolean admin, boolean enable) {
        this.idUser = idUser;
        this.username = username;
        this.roles = roles;
        this.admin = admin;
        this.enable = enable;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Rol> getRoles() {
        return roles;
    }

    public void setRoles(List<Rol> roles) {
        this.roles = roles;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(idUser, user.idUser) && Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUser, username);
    }
}
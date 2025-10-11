package com.eventosuy.model;

import com.eventosuy.model.datatypes.DTUsuario;

public abstract class Usuario {

    private String nickname;
    private String nombre;
    private String email;
    private String password;
    private String image;

    protected Usuario(DTUsuario usuario) {
        this.nickname = usuario.getNickname();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
        this.password = usuario.getPassword();
        this.image = usuario.getImage();
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }

    public String getImage() {
        return image;
    }

    // Setters protected para uso de subclases
    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    protected void setNickname(String nickname) {
        this.nickname = nickname;
    }

    protected void setEmail(String email) {
        this.email = email;
    }

    protected void setPassword(String password) {
        this.password = password;
    }

    protected void setImage(String image) {
        this.image = image;
    }

    public abstract DTUsuario getDT();
}

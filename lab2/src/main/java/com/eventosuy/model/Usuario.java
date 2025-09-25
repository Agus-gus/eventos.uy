package com.eventosuy.model;

import com.eventosuy.model.datatypes.DTUsuario;

public abstract class Usuario {

    protected String nickname;
    protected String nombre;
    protected String email;
    protected String password;

    protected Usuario(DTUsuario usuario) {
        this.nickname = usuario.getNickname();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
        this.password = usuario.getPassword();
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

    public abstract DTUsuario getDT();
}

package java.com.eventosuy.model;

import java.com.eventosuy.model.datatypes.DTUsuario;

public abstract class Usuario {

    protected String nickname;
    protected String nombre;
    protected String email;
    protected String password;
    protected String image;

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

    public abstract DTUsuario getDT();
}

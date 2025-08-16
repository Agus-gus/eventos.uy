package logica;

import logica.datatypes.DTUsuario;

public abstract class Usuario {

    private String nickname;
    private String nombre;
    private String email;

    protected Usuario(DTUsuario usuario) {
        this.nickname = usuario.getNickname();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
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

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract DTUsuario getDT();
}

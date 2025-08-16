package logica;

public abstract class Usuario {

    private String nickname;
    private String nombre;
    private String email;

    protected Usuario(String nickname, String nombre, String email) {
	this.nickname = nickname;
	this.email = email;
	this.nombre = nombre;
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

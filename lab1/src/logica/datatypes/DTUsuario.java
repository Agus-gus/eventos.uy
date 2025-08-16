package logica.datatypes;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public abstract class DTUsuario{
        
    private String nickname;
    private String email;
    private String nombre;

    //Creadores

    protected DTUsuario() {
    }

    protected DTUsuario(String nickname, String email, String nombre) {
        this.nickname = nickname;
        this.email = email;
        this.nombre = nombre;
    }

    //Getters

    public String getNickname() {
        return nickname;
    }
    
    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    //Setters

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
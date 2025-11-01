package logica.datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSeeAlso;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlSeeAlso({ DTAsistente.class, DTOrganizador.class })
public abstract class DTUsuario{
        
    private String nickname;
    private String email;
    private String nombre;
    private String password;
    private String image;

    //Creadores

    protected DTUsuario() {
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

    public String getPassword() {
        return password;
    }

    public String getImage() {
        return image;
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

    public void setPassword(String password) {
        this.password = password;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
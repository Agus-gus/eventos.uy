package logica.datatypes;

import java.util.List;
import java.util.ArrayList;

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
    
    private ArrayList<String> seguidores;
	private ArrayList<String> seguidos;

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

    public List<String> getSeguidores() {
		return seguidores;
	}

	public List<String> getSeguidos() {
		return seguidos;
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

    public void setSeguidores(List<String> seguidores) {
		this.seguidores = new ArrayList<>(seguidores);
	}

	public void setSeguidos(List<String> seguidos) {
		this.seguidos = new ArrayList<>(seguidos);
	}
}
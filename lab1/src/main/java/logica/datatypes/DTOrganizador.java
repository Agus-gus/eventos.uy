package logica.datatypes;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DtOrganizador")
public class DTOrganizador extends DTUsuario {

    private String descripcion;
    private String link;
    private ArrayList<String> ediciones;

    // Creadores

    public DTOrganizador() {
        super();
    }

    // Getters

    public String getDescripcion() {
        return descripcion;
    }

    public String getLink() {
        return link;
    }

    public List<String> getEdiciones() {
	    return ediciones;
    }


    // Setters

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setEdiciones(List<String> ediciones) {
        this.ediciones = new ArrayList<>(ediciones);
    }
}

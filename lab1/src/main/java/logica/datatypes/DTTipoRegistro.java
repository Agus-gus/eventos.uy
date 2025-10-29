package logica.datatypes;

import java.util.List;
import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTTipoRegistro {
    private String nombre;
    private String descripcion;
    private float costo;
    private int cupo;
    private String edicion;
    private ArrayList<String> patrocinadores;
    private ArrayList<String> registros;

    // Creadores
    public DTTipoRegistro() {
        // Constructor vacío
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public float getCosto() {
        return costo;
    }

    public int getCupos() {
        return cupo;
    }

    public String getEdicion() {
        return edicion;
    }

    public List<String> getPatrocinadores() {
        return patrocinadores;
    }

    public List<String> getRegistros() {
        return registros;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public void setPatrocinadores(List<String> patrocinadores) {
        this.patrocinadores = (ArrayList<String>) patrocinadores;
    }

    public void setRegistros(List<String> registros) {
        this.registros = (ArrayList<String>) registros;
    }
}

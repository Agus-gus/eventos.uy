package logica.datatypes;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class DTTipoRegistro {
    private String nombre;
    private String descripcion;
    private float costo;
    private int cupo;
    private DTEdicion edicion;
    private ArrayList<DTPatrocinio> patrocinadores;
    private ArrayList<DTRegistro> registros;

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

    public DTEdicion getEdicion() {
        return edicion;
    }

    public ArrayList<DTPatrocinio> getPatrocinadores() {
        return patrocinadores;
    }

    public ArrayList<DTRegistro> getRegistros() {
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

    public void setEdicion(DTEdicion edicion) {
        this.edicion = edicion;
    }

    public void setPatrocinadores(ArrayList<DTPatrocinio> patrocinadores) {
        this.patrocinadores = patrocinadores;
    }

    public void setRegistros(ArrayList<DTRegistro> registros) {
        this.registros = registros;
    }

}

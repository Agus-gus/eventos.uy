package logica.datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class DTEvento {

    private String nombre;
    private String descripcion;
    private String sigla;
    private String fechaAlta;
    private ArrayList<DTEdicion> ediciones;
    private ArrayList<DTCategoria> categorias;

    // Creadores
    public DTEvento() {
        // Constructor vacío
    }

    public DTEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta,
            Map<String, DTEdicion> ediciones, ArrayList<DTCategoria> categorias) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.sigla = sigla;
        this.fechaAlta = fechaAlta.toString();
        for (String nombreEdicion : ediciones.keySet()) {
            this.ediciones.add(ediciones.get(nombreEdicion)); // Estoy para pasarle por parametro un Map<String,
                                                              // Edicion> y crear los DT en esta iteracion
        }
        this.categorias = categorias; // lo mismo con categorias
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getSigla() {
        return sigla;
    }

    public LocalDate getFechaAlta() {
        return LocalDate.parse(fechaAlta);
    }

    public ArrayList<DTEdicion> getEdiciones() {
        return ediciones;
    }

    public ArrayList<DTCategoria> getCategorias() {
        return categorias;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta.toString();
    }

    public void setEdiciones(ArrayList<DTEdicion> ediciones) {
        this.ediciones = ediciones;
    }

    public void setCategorias(ArrayList<DTCategoria> categorias) {
        this.categorias = categorias;
    }
}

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

    public Map<String, DTEdicion> getEdiciones() {
        Map<String, DTEdicion> mapEdiciones = new HashMap<>();
        for (DTEdicion edicion : ediciones) {
            mapEdiciones.put(edicion.getNombre(), edicion);
        }
        return mapEdiciones;
    }

    public Map<String, DTCategoria> getCategorias() {
        Map<String, DTCategoria> mapCategorias = new HashMap<>();
        for (DTCategoria categoria : categorias) {
            mapCategorias.put(categoria.getNombre(), categoria);
        }
        return mapCategorias;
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

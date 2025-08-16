package logica;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import logica.datatypes.DTCategoria;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;

public class Evento {

    private String nombre;
    private String sigla;
    private String descripcion;
    private LocalDate fechaAlta;

    private List<Categoria> categorias;
    private Map<String, Edicion> ediciones;

    public List<Categoria> getCat() {
        return this.categorias;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public String getSigla() {
        return this.sigla;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    public DTEvento getDT() {
        ArrayList<DTCategoria> categorias = new ArrayList<DTCategoria>();
        for (Categoria cat : this.categorias) {
            categorias.add(cat.getDT());
        }

        Map<String, DTEdicion> ediciones = new HashMap<String, DTEdicion>();
        for (String nombre : this.ediciones.keySet()) {
            DTEdicion dtEd = this.ediciones.get(nombre).getDT();
            ediciones.put(nombre, dtEd);
        }

        DTEvento dt = new DTEvento(
                this.nombre,
                this.descripcion,
                this.sigla,
                this.fechaAlta,
                ediciones,
                categorias);

        return dt;
    }
}

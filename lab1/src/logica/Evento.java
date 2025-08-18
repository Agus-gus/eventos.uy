package logica;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import logica.ManejadorEventos;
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

    public Evento(DTEvento dtEvento) {
        ManejadorEventos MEV = ManejadorEventos.getInstancia();
        this.nombre = dtEvento.getNombre();
        this.sigla = dtEvento.getSigla();
        this.descripcion = dtEvento.getDescripcion();
        this.fechaAlta = dtEvento.getFechaAlta();
        this.categorias = new ArrayList<>();
        for (DTCategoria dtCategoria : dtEvento.getCategorias().values()) {
            Categoria categoria = MEV.getCategoria(dtCategoria.getNombre());
            if (categoria != null) {
                this.categorias.add(categoria);
            }
        }
        this.ediciones = new HashMap<>();
    }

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
        DTEvento dt = new DTEvento();
        dt.setNombre(nombre);
        dt.setDescripcion(descripcion);
        dt.setSigla(sigla);
        dt.setFechaAlta(fechaAlta);
        ArrayList<DTEdicion> listEdiciones = new ArrayList<>();
        for (Edicion edicion : ediciones.values()) {
        	listEdiciones.add(edicion.getDT());
        }
        dt.setEdiciones(listEdiciones);
        ArrayList<DTCategoria> listCategorias = new ArrayList<>();
        for (Categoria categoria : categorias) {
        	listCategorias.add(categoria.getDT());
        }
        dt.setCategorias(listCategorias);

        return dt;
    }
}

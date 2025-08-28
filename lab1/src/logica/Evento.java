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
        for (String nomCategoria : dtEvento.getCategorias()) {
            Categoria categoria = MEV.getCategoria(nomCategoria);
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

    public DTEvento getDT() {
        DTEvento dt = new DTEvento();
        dt.setNombre(nombre);
        dt.setDescripcion(descripcion);
        dt.setSigla(sigla);
        dt.setFechaAlta(fechaAlta);
        ArrayList<String> listEdiciones = new ArrayList<String>();
        for (Edicion edicion : ediciones.values()) {
        	listEdiciones.add(edicion.getNombre());
        }
        dt.setEdiciones(listEdiciones);
        ArrayList<String> listCategorias = new ArrayList<String>();
        for (Categoria categoria : categorias) {
        	listCategorias.add(categoria.getNombre());
        }
        dt.setCategorias(listCategorias);

        return dt;
    }
    
    public void addEdicion(Edicion edicion) {
    	this.ediciones.put(edicion.getNombre(), edicion);
    }
}

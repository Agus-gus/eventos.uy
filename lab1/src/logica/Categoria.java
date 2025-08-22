package logica;

import java.util.HashMap;
import java.util.Map;

import logica.datatypes.DTCategoria;

public class Categoria {

    private String nombre;
    private Map<String, Evento> eventos;

    public Categoria(String nombre) {
    	this.nombre = nombre;
    	
    	this.eventos = new HashMap<String, Evento>();
    }
    
    public String getNombre() {
        return this.nombre;
    }

    public Map<String, Evento> getEventos() {
        return this.eventos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEventos(HashMap<String, Evento> eventos) {
        this.eventos = eventos;
    }

    public DTCategoria getDT() {
        DTCategoria dt = new DTCategoria();
        dt.setNombre(nombre);

        return dt;
    }
}

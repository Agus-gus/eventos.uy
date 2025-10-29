package logica;

import java.util.HashMap;
import java.util.Map;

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
}

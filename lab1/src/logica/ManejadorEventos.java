package logica;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class ManejadorEventos {
    private static ManejadorEventos instancia = null;
    private Map<String, Evento> eventos;
    private Set<Categoria> categorias;

    private ManejadorEventos() {
        this.eventos = new HashMap<String, Evento>();
        this.categorias = new HashSet<Categoria>();
    }

    public static ManejadorEventos getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorEventos();
        }
        return instancia;
    }

    public void addEvento(Evento paq) {
        eventos.put(paq.getNombre(), paq);
    }

    public Evento getEvento(String nombre) {
        return eventos.get(nombre);
    }

    public Evento[] getEventos() {
        if (eventos.isEmpty()) {
            return null;
        } else {
            Collection<Evento> coleccion = eventos.values();
            Object[] array = coleccion.toArray();
            Evento[] ret = new Evento[array.length];
            for (int i = 0; i < array.length; i++) {
                ret[i] = (Evento) array[i];
            }
            
            return ret;
        }
    }

    public void addCategoria(Categoria cat) {
        categorias.add(cat);
    }

    public Categoria getCategoria(String nombre) {
        for (Categoria c : categorias) {
            if (c.getNombre().equals(nombre)) {
                return c;
            }
        }
        return null;
    }

    public Categoria[] getCategorias() {
        if (categorias.isEmpty()) {
            return null;
        } else {
            Object[] array = categorias.toArray();
            Categoria[] ret = new Categoria[array.length];
            for (int i = 0; i < array.length; i++) {
                ret[i] = (Categoria) array[i];
            }
            
            return ret;
        }
    }
}


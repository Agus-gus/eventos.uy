package logica;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ManejadorEventos {
    private static ManejadorEventos instancia = null;
    private Map<String, Evento> eventos;
    private Set<Categoria> categorias;
    private Map<String, Edicion> ediciones;

    private ManejadorEventos() {
        this.eventos = new HashMap<String, Evento>();
        this.categorias = new HashSet<Categoria>();
        this.ediciones = new HashMap<String, Edicion>();
    }

    public static ManejadorEventos getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorEventos();
        }
        return instancia;
    }

    public void addEdicion(Edicion edicion) {
        this.ediciones.put(edicion.getNombre(), edicion);
    }

    public void addEvento(Evento evento) {
        this.eventos.put(evento.getNombre(), evento);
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
            for (int idx = 0; idx < array.length; idx++) {
                ret[idx] = (Evento) array[idx];
            }

            return ret;
        }
    }

    public Edicion[] getEdiciones() {
        if (ediciones.isEmpty())
            return null;
        else {
            Collection<Edicion> coleccion = ediciones.values();
            Object[] array = coleccion.toArray();
            Edicion[] ret = new Edicion[array.length];
            for (int idx = 0; idx < array.length; ++idx) {
                ret[idx] = (Edicion) array[idx];
            }

            return ret;
        }
    }

    public Edicion getEdicion(String nombre) {
        return this.ediciones.get(nombre);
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

package logica;

import java.util.HashMap;
import java.util.Map;

import logica.datatypes.DTOrganizador;
import logica.datatypes.DTEdicion;

public class Organizador extends Usuario {

    private String descripcion;
    private String link;

    private Map<String, Edicion> ediciones; // key nombre edicion de evento

    // Creadores

    public Organizador(DTOrganizador dtOrganizador) {
        super(dtOrganizador);
        this.descripcion = dtOrganizador.getDescripcion();
        this.link = dtOrganizador.getLink();
        this.ediciones = new HashMap<String, Edicion>();
    }

    // Getters

    public String getDescripcion() {
        return descripcion;
    }

    public String getLink() {
        return link;
    }

    public Map<String, Edicion> getEdiciones() {
        return ediciones;
    }

    public Edicion getEdicion(String nombreEdicion) {
        return this.ediciones.get(nombreEdicion);
    }

    public DTEdicion getDTEdicion(String nombreEdicion) {
        if (this.ediciones.get(nombreEdicion) != null) {
            return this.ediciones.get(nombreEdicion).getDT();
        }
        return null;
    }

    public DTOrganizador getDT() {
        String nickname = this.getNickname();
        String email = this.getEmail();
        String nombre = this.getNombre();
        String descripcion = this.descripcion;
        String link = this.link;
        Map<String, DTEdicion> ediciones = new HashMap<>();
        for (Edicion edicion : this.ediciones.values()) {
            ediciones.put(edicion.getNombre(), edicion.getDT());
        }
        DTOrganizador ret = new DTOrganizador();
        ret.setNickname(nickname);
        ret.setEmail(email);
        ret.setNombre(nombre);
        ret.setDescripcion(descripcion);
        ret.setLink(link);
        ret.setEdiciones(ediciones);
        return ret;
    }

    // Setters

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setEdiciones(Map<String, Edicion> ediciones) {
        this.ediciones = ediciones;
    }

    public void agregarEdicion(Edicion edicion) {
        this.ediciones.put(edicion.getNombre(), edicion);
    }
}

package logica;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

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
        String descripcion = this.getDescripcion();
        String link = this.getLink();
        String password = this.getPassword();
        String image = this.getImage();

        List<String> ediciones = new ArrayList<>();
        for (Edicion edicion : this.getEdiciones().values()) {
            ediciones.add(edicion.getNombre());
        }

        List<String> seguidores_list = new ArrayList<String>();
        for (String seguidor : this.getSeguidores().keySet())
        	seguidores_list.add(seguidor);

        List<String> seguidos_list = new ArrayList<String>();
        for (String seguido : this.getSiguiendo().keySet())
        	seguidos_list.add(seguido);

        DTOrganizador ret = new DTOrganizador();
        ret.setNickname(nickname);
        ret.setEmail(email);
        ret.setNombre(nombre);
        ret.setPassword(password);
        ret.setDescripcion(descripcion);
        ret.setLink(link);
        ret.setEdiciones(ediciones);
        ret.setImage(image);
        ret.setSeguidores(seguidores_list);
        ret.setSeguidos(seguidos_list);
        return ret;
    }

    public void addEdicion(Edicion edicion) {
        this.ediciones.put(edicion.getNombre(), edicion);
    }

    public void modificar(DTOrganizador dtOrganizador) {
        this.descripcion = dtOrganizador.getDescripcion();
        this.link = dtOrganizador.getLink();
        this.setNombre(dtOrganizador.getNombre());
        this.setPassword(dtOrganizador.getPassword());
        this.setImage(dtOrganizador.getImage());
    }
}

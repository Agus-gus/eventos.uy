package logica.datatypes;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class DTOrganizador extends DTUsuario {

    private String descripcion;
    private String link;
    private ArrayList<DTEdicion> ediciones;

    // Creadores

    public DTOrganizador() {
        super();
    }

    public DTOrganizador(String nickname, String email, String nombre, String descripcion, String link,  Map<String, DTEdicion> ediciones) {
        super(nickname, nombre, email);
        this.descripcion = descripcion;
        this.link = link.toString();
        this.ediciones = new ArrayList<>();
        for (DTEdicion edicion : ediciones.values()) {
            this.ediciones.add(edicion);
        }
        this.institucion = institucion;
    }

    // Getters

    public String getDescripcion() {
        return descripcion;
    }

    public String getLink() {
        return link;
    }

    public Map<String, DTEdicion> getEdicions() {
        Map<String, DTEdicion> mapEdiciones = new HashMap<>();
        for (DTEdicion res : ediciones) {
            mapEdiciones.put(res.getNombre(), res);
        }
	    return mapEdiciones;
    }

    public DTEdicion getEdicion(String nombreEdicion) {
        DTEdicion res = null;
        for (DTEdicion iter : this.ediciones) {
        	if (iter.getNombre().equals(nombreEdicion)) {
        		res = iter;
        	}
        }
		return res;
    }

    // Setters

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setEdiciones(Map<String, DTEdicion> ediciones) {
        this.ediciones = new ArrayList<>(ediciones.values());
    }
}

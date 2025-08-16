package logica;

import java.util.HashMap;
import java.util.Map;

import logica.datatypes.DTInstitucion;

public class Institucion {

    private String nombre;
    private String descripcion;
    private String link;

    private Map<String, Asistente> integrantes; // key nickname Asistente
    private Map<String, Patrocinio> patrocinios; // key nombre TipoRegistro

    public Institucion(DTInstitucion institucion) {
    	this.nombre = institucion.getNombre();
    	this.descripcion = institucion.getDescripcion();
    	this.link = institucion.getLink();
		this.integrantes = new HashMap<String, Asistente>();
		this.patrocinios = new HashMap<String, Patrocinio>();
    }
    
    public String getNombre() {
        return this.nombre;
    }

    public String getDesc() {
        return this.descripcion;
    }

    public String getlink() {
        return this.link;
    }

    public Map<String, Asistente> getIntegrantes() {
        return this.integrantes;
    }

    public Map<String, Patrocinio> getPatrocinios() {
        return this.patrocinios;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDesc(String desc) {
        this.descripcion = desc;
    }

    public void setlink(String link) {
        this.link = link;
    }

    public void setIntegrantes(Map<String, Asistente> integrantes) {
        this.integrantes = integrantes;
    }

    public void setPatrocinios(Map<String, Patrocinio> patrocinios) {
        this.patrocinios = patrocinios;
    }

    public DTInstitucion getDT() {
        DTInstitucion dt = new DTInstitucion();
        dt.setNombre(nombre);
        dt.setDescripcion(descripcion);
        dt.setLink(link);
        return dt;
    }
}

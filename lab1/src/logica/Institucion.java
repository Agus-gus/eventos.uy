package logica;

import java.util.Map;

import logica.datatypes.DTInstitucion;

public class Institucion {

    private String nombre;
    private String descripcion;
    private String link;

    private Map<String, Asistente> integrantes;
    private Map<Integer, Patrocinio> patrocinios;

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

    public Map<Integer, Patrocinio> getPatrocinios() {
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

    public void setPatrocinios(Map<Integer, Patrocinio> patrocinios) {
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

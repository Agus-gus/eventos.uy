package logica;

import java.util.Map;

public class Institucion {

    private String nombre;
    private String desc;
    private String link;

    private Map<String, Asistente> integrantes;
    private Map<Integer, Patrocinio> patrocinios;

    public String getNombre() {
        return this.nombre;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getlink() {
        return this.link;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setlink(String link) {
        this.link = link;
    }
}

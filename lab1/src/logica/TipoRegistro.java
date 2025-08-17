package logica;

import java.util.ArrayList;
import java.util.Map;

import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;

public class TipoRegistro {

    private String nombre;
    private String descripcion;
    private float costo;
    private int cupo;

    private Map<String, Registro> registros; // KEY: nickname del asistente
    private Map<String, Patrocinio> patrocinios; // KEY: nombre de la institucion
    private Edicion edicion;

    public Map<String, Registro> getRegistros() {
        return this.registros;
    }

    public Map<String, Patrocinio> getPatrocinios() {
        return this.patrocinios;
    }

    public Edicion getEdicion() {
        return this.edicion;
    }

    public int getCupo() {
        return this.cupo;
    }

    public float getCosto() {
        return this.costo;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setRegistros(Map<String, Registro> registros) {
        this.registros = registros;
    }

    public void setPatrocinios(Map<String, Patrocinio> patrocinios) {
        this.patrocinios = patrocinios;
    }

    public void setEdicion(Edicion edicion) {
        this.edicion = edicion;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void addRegistro(Registro registro) {
        String nickname = registro.getAsist().getNickname();
        this.registros.put(nickname, registro);
    }

    public void addPatrocinio(Patrocinio patrocinio) {
        String nombre = patrocinio.getInstitucion().getNombre();
        this.patrocinios.put(nombre, patrocinio);
    }
    
    public DTTipoRegistro getDT() {
    	DTTipoRegistro ret = new DTTipoRegistro();
    	ret.setNombre(nombre);
    	ret.setCosto(costo);
    	ret.setCupo(cupo);
    	ret.setDescripcion(descripcion);
    	ret.setEdicion(edicion.getDT());
		ArrayList<DTRegistro> listRegistros = new ArrayList<>();
		for (Registro registro : this.registros.values()) {
			listRegistros.add(registro.getDT());
		}
    	ret.setRegistros(listRegistros);

		ArrayList<DTPatrocinio> listPatrocinios = new ArrayList<>();
		for (Patrocinio patrocinio: this.patrocinios.values()) {
			listPatrocinios.add(patrocinio.getDT());
		}
    	ret.setPatrocinadores(listPatrocinios);
    	
    	
    	return ret;
    }
    public TipoRegistro(DTTipoRegistro tipoRegistro){
        this.nombre = tipoRegistro.getNombre();
        this.descripcion = tipoRegistro.getDescripcion();
        this.costo = tipoRegistro.getCosto();
        this.cupo = tipoRegistro.getCupos();
        this.edicion = null;
        this.registros = null;
        this.patrocinios = null;
    }
    // Creadores
}

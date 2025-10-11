package com.eventosuy.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;


import com.eventosuy.model.datatypes.DTTipoRegistro;

public class TipoRegistro {

    private String nombre;
    private String descripcion;
    private float costo;
    private int cupo;
    private int anotados;

    private Map<String, Registro> registros; // KEY: nickname del asistente
    private Map<String, Patrocinio> patrocinios; // KEY: nombre de la institucion
    private Edicion edicion;

    // Creadores
    public TipoRegistro(DTTipoRegistro tipoRegistro) {
        this.nombre = tipoRegistro.getNombre();
        this.descripcion = tipoRegistro.getDescripcion();
        this.costo = tipoRegistro.getCosto();
        this.cupo = tipoRegistro.getCupos();
        this.anotados = 0;
        
        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        this.edicion = mEventos.getEdicion(tipoRegistro.getEdicion());

        this.registros = new HashMap<String, Registro>();
        this.patrocinios = new HashMap<String, Patrocinio>();
    }

    public Map<String, Registro> getRegistros() {
        return this.registros;
    }

    public Map<String, Patrocinio> getPatrocinios() {
        return this.patrocinios;
    }

    public Patrocinio getPatrocinio(String nombreInstitucion) {
        return this.patrocinios.get(nombreInstitucion);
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

	public int getAnotados() {
		return anotados;
	}

    public void setEdicion(Edicion edicion) {
        this.edicion = edicion;
    }

	public void anotar() {
		this.anotados++;
	}

    public void addRegistro(Registro registro) {
        String nickname = registro.getAsistente().getNickname();
        this.registros.put(nickname, registro);
        
        ++this.anotados;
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
        ret.setEdicion(edicion.getNombre());
        List<String> listRegistros = new ArrayList<>();
        for (Registro registro : this.registros.values()) {
            listRegistros.add(registro.getAsistente().getNickname());
        }
        ret.setRegistros(listRegistros);

        List<String> listPatrocinios = new ArrayList<>();
        for (Patrocinio patrocinio : this.patrocinios.values()) {
            listPatrocinios.add(patrocinio.getInstitucion().getNombre());
        }
        ret.setPatrocinadores(listPatrocinios);

        return ret;
    }
}

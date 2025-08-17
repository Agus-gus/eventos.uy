package logica;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

import logica.datatypes.DTAsistente;
import logica.datatypes.DTRegistro;
import logica.ManejadorUsuarios;

public class Asistente extends Usuario {

    private String apellido;
    private LocalDate fechaNacimiento;

    // KEY: nombre edicion de evento
    private Map<String, Registro> registros;
	private Institucion institucion;

    // Creadores

	public Asistente(DTAsistente dtAsistente) {
		super(dtAsistente);
		this.apellido = dtAsistente.getApellido();
		this.fechaNacimiento = dtAsistente.getFechaNacimiento();
		this.registros = new HashMap<String, Registro>();
		
		if (dtAsistente.getInstitucion() != null) {
			ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
			this.institucion = manejadorUsuarios.getInstitucion(dtAsistente.getInstitucion());
		}
	}

    // Getters
    public String getApellido() {
		return apellido;
    }

    public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
    }

    public Map<String, Registro> getRegistros() {
		return registros;
    }

    public Registro getRegistro(String nombreEdicion) {
		return this.registros.get(nombreEdicion);
    }

    public DTRegistro getDTRregistro(String nombreEdicion) {
		if (this.registros.get(nombreEdicion) != null) {
			return this.registros.get(nombreEdicion).getDT();
		}
		return null;
    }

	public Institucion getInstitucion() {
		return institucion;
	}

    public DTAsistente getDT() {
		String nickname = this.getNickname();
		String email = this.getEmail();
		String nombre = this.getNombre();
		String apellido = this.apellido;
		String institucion = null;
		if (this.institucion != null) {
			institucion = this.institucion.getNombre();
    	}
		LocalDate fechaNacimiento = this.fechaNacimiento;
		Map<String, DTRegistro> registros = new HashMap<>();
		for (Registro registro : this.registros.values()) {
			registros.put(registro.getNombreEdicion(), registro.getDT());
		}
		DTAsistente ret = new DTAsistente();
		ret.setNickname(nickname);
		ret.setEmail(email);
		ret.setNombre(nombre);
		ret.setApellido(apellido);
		ret.setFechaNacimiento(fechaNacimiento);
		ret.setInstitucion(institucion);
		ret.setRegistros(registros);
		return ret;
    }

    // Setters

    public void setApellido(String apellido) {
		this.apellido = apellido;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
    }

    public void setRegistros(Map<String, Registro> registros) {
		this.registros = registros;
    }

	public void setInstitucion(Institucion institucion) {
		this.institucion = institucion;
	}

	public void agregarRegistro(Registro registro) {
		this.registros.put(registro.getNombreEdicion(), registro);
	}
}

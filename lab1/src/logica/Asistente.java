package logica;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

import logica.datatypes.DTAsistente;
import logica.datatypes.DTPasajero;
import logica.datatypes.DTReserva;
import logica.datatypes.enumerados.TDocumento;
import logica.datatypes.enumerados.TipoAsiento;

public class Asistente extends Usuario {

    private String apellido;
    private LocalDate fechaNacimiento;

    // KEY: nombre edicion de evento
    private Map<String, Registro> registros;
	private Institucion institucion;

    // Creadores

    public Asistente(String nickname, String email, String nombre, String apellido, LocalDate fechaNacimiento, Institucion institucion = null) {
		super(nickname, nombre, email);
		this.apellido = apellido;
		this.fechaNacimiento = fechaNacimiento;
		this.registros = new HashMap<String, Registro>();
		this.institucion = institucion;
    }

	public Asistente(DTAsistente dtAsistente) {
		super(dtAsistente.getNickname(), dtAsistente.getEmail(), dtAsistente.getNombre());
		this.apellido = dtAsistente.getApellido();
		this.fechaNacimiento = dtAsistente.getFechaNacimiento();
		this.registros = new HashMap<String, Registro>();
		this.institucion = dtAsistente.getInstitucion();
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
		String nickname = this.nickname;
		String email = this.email
		String nombre = this.nombre;
		String apellido = this.apellido;
		String institucion = this.institucion.getNombre();
		LocalDate fechaNacimiento = this.fechaNacimiento;
		Map<String, DTRegistro> registros = new HashMap<>();
		for (Registro registro : this.registros.values()) {
			registros.put(registro.getNombreEdicion(), registro.getDT());
		}
		DTAsistente ret = new DTAsistente(nombre, nickname, email, nombre, apellido, fechaNacimiento, registros, institucion);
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

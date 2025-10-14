package logica;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ManejadorUsuarios {
    private static ManejadorUsuarios instancia = null;
    private Map<String, Asistente> asistentes;
    private Map<String, Organizador> organizadores;
    private Map<String, Institucion> instituciones;

    private ManejadorUsuarios() {
		this.asistentes = new HashMap<String, Asistente>();
		this.organizadores = new HashMap<String, Organizador>();
		this.instituciones = new HashMap<String, Institucion>();
    }

    public static ManejadorUsuarios getInstancia() {
		if (instancia == null) {
			instancia = new ManejadorUsuarios();
		}
		return instancia;
    }

	// Asistente
    public void addAsistente(Asistente asistente) {
		this.asistentes.put(asistente.getNickname(), asistente);
    }

    public Asistente getAsistente(String nickname) {
		return this.asistentes.get(nickname);
    }

    public Asistente getAsistenteConEmail(String email) {
		Collection<Asistente> coleccion = asistentes.values(); // crea un array con los asistentes
		for (Asistente c : coleccion) {
			if (c.getEmail().equals(email)) {
			return c;
			}
		}
		return null;
    }

    public Asistente[] getAsistentes() {
		if (this.asistentes.isEmpty()) {
			return null;
		} else {
			Collection<Asistente> coleccion = asistentes.values();
			if (coleccion == null)
				return new Asistente[0];

			Object[] array = coleccion.toArray();
			Asistente[] ret = new Asistente[array.length];
			for (int i = 0; i < array.length; i++)
				ret[i] = (Asistente) array[i];

			return ret;
		}
    }

	// Organizador
    public void addOrganizador(Organizador organizador) {
		this.organizadores.put(organizador.getNickname(), organizador);
    }

    public Organizador getOrganizador(String nickname) {
		return this.organizadores.get(nickname);
    }

    public Organizador getOrganizadorConEmail(String email) {
		Collection<Organizador> coleccion = organizadores.values(); // crea un array con los organizadores
		for (Organizador c : coleccion) {
			if (c.getEmail().equals(email)) {
				return c;
			}
		}
		return null;
    }

    public Organizador[] getOrganizadores() {
		if (this.organizadores.isEmpty()) {
			return null;
		} else {
			Collection<Organizador> coleccion = organizadores.values();
			if (coleccion == null) {
			return new Organizador[0];
			}
			Object[] array = coleccion.toArray();
			Organizador[] ret = new Organizador[array.length];
			for (int i = 0; i < array.length; i++) {
			ret[i] = (Organizador) array[i];
			}
			return ret;
		}
    }

	// Institucion
	public void addInstitucion(Institucion institucion) {
		this.instituciones.put(institucion.getNombre(), institucion);
	}

	public Institucion getInstitucion(String nombre) {
		return this.instituciones.get(nombre);
	}

	public Institucion[] getInstituciones() {
		if (this.instituciones.isEmpty()) {
			return null;
		} else {
			Collection<Institucion> coleccion = instituciones.values();
			if (coleccion == null) {
			return new Institucion[0];
			}
			Object[] array = coleccion.toArray();
			Institucion[] ret = new Institucion[array.length];
			for (int i = 0; i < array.length; i++) {
			ret[i] = (Institucion) array[i];
			}
			return ret;
		}
	}
}

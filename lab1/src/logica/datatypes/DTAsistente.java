package logica.datatypes;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class DTAsistente extends DTUsuario {

    private String apellido;
    private String fechaNacimiento;
    private ArrayList<DTRegistro> registros;
    private String institucion;

    // Creadores

    public DTAsistente() {
        super();
    }

    public DTAsistente(String nickname, String email, String nombre, String apellido, LocalDate fechaNacimiento,  Map<String, DTRegistro> registros, String institucion) {
        super(nickname, nombre, email);
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento.toString();
        this.registros = new ArrayList<>();
        for (String nombreEdicion : registros.keySet()) {
            this.registros.add(registros.get(nombreEdicion));
        }
        this.institucion = institucion;
    }

    // Getters

    public String getApellido() {
	return apellido;
    }

    public LocalDate getFechaNacimiento() {
	return LocalDate.parse(fechaNacimiento);
    }

    public Map<String, DTRegistro> getRegistros() {
        Map<String, DTRegistro> mapRegistros = new HashMap<>();
        for (DTRegistro res : registros) {
            mapRegistros.put(res.getNombreEdicion(), res);
        }
	    return mapRegistros;
    }

    public DTRegistro getRegistro(String nombreEdicion) {
        DTRegistro res = null;
        for (DTRegistro iter : this.registros) {
        	if (iter.getNombreEdicion().equals(nombreEdicion)) {
        		res = iter;
        	}
        }
		return res;
    }

    public String getInstitucion() {
        return institucion;
    }

    // Setters

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento.toString();
    }

    public void setRegistros(Map<String, DTRegistro> registros) {
        this.registros = new ArrayList<>(registros.values());
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }
}

package logica.datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DtAsistente")
public class DTAsistente extends DTUsuario {

    private String apellido;
    private String fechaNacimiento;
    private ArrayList<String> registros;
    private String institucion;

    // Creadores

    public DTAsistente() {
        super();
    }

    // Getters

    public String getApellido() {
	return apellido;
    }

    public LocalDate getFechaNacimiento() {
	return LocalDate.parse(fechaNacimiento);
    }

    public List<String> getRegistros() {
	    return registros;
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

    public void setRegistros(List<String> registros) {
        this.registros = new ArrayList<>(registros);
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }
}

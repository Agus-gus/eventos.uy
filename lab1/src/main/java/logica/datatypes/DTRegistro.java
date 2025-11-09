package logica.datatypes;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTRegistro{
    private String fechaAlta;
    private float costo;
    private String codigo;
    private String nombreInstitucion;

    private String tipoRegistro;
    private String asistente;
    private String edicion;

    private boolean asistencia;
    
    // Creadores
    public DTRegistro() {
        // Constructor vacío
    }   

    // Getters
    public LocalDate getFechaReg() {
        return LocalDate.parse(fechaAlta);
    }

    public float getCosto() {
        return costo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreInstitucion() {
        return nombreInstitucion;
    }

    public String getTipoRegistro() {
        return tipoRegistro;
    }

    public String getAsistente() {
        return asistente;
    }

    public String getEdicion() {
        return edicion;
    }

    public boolean getAsistencia() {
        return asistencia;
    }

    // Setters

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta.toString();
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombreInstitucion(String nombreInstitucion) {
        this.nombreInstitucion = nombreInstitucion;
    }

    public void setTipoRegistro(String tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public void setAsistente(String asistente) {
        this.asistente = asistente;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public void setAsistencia(boolean asistencia) {
        this.asistencia = asistencia;
    }
}

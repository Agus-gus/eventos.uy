package logica.datatypes;

import java.time.LocalDate;

public class DTRegistro{
    private String fechaAlta;
    private float costo;
    private String codigo;
    private String nombreInstitucion;
    private DTTipoRegistro tipoRegistro;
    private DTAsistente asistente;
    private DTEdicion edicion;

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

    public DTTipoRegistro getTipoRegistro() {
        return tipoRegistro;
    }

    public DTAsistente getAsistente() {
        return asistente;
    }

    public DTEdicion getEdicion() {
        return edicion;
    }

    public String getNombreEdicion() {
        return edicion.getNombre();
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

    public void setTipoRegistro(DTTipoRegistro tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public void setAsistente(DTAsistente asistente) {
        this.asistente = asistente;
    }

    public void setEdicion(DTEdicion edicion) {
        this.edicion = edicion;
    }

}
package logica.datatypes;

import java.time.LocalDate;

public class DTRegistro{
    private String fechaReg;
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

    public DTRegistro(LocalDate fechaReg, float costo, String codigo, String nombreInstitucion, DTTipoRegistro tipoRegistro, DTAsistente asistente, DTEdicion edicion) {
        this.fechaReg = fechaReg.toString();
        this.costo = costo;
        this.codigo = codigo;
        this.nombreInstitucion = nombreInstitucion;
        this.tipoRegistro = tipoRegistro;
        this.asistente = asistente;
        this.edicion = edicion;
    }

    // Getters
    public LocalDate getFechaReg() {
        return LocalDate.parse(fechaReg);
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

    public void setFechaReg(LocalDate fechaReg) {
        this.fechaReg = fechaReg.toString();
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
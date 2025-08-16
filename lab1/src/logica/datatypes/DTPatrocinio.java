package logica.datatypes;

import java.time.LocalDate;
import java.util.ArrayList;


import logica.enums.NivelPatrocinio;

public class DTPatrocinio{
    private String codigo;
    private String fechaAlta;
    private float monto;
    private int cantidadRegistros;
    private NivelPatrocinio nivelPatrocinio;
    private DTTipoRegistro tipoRegistro;
    private DTEdicion edicion;
    private DTInstitucion institucion;
    private ArrayList<DTRegistro> registros;

    // Creadores
    public DTPatrocinio() {
        // Constructor vacío
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaAlta() {
        return LocalDate.parse(fechaAlta);
    }

    public float getMonto() {
        return monto;
    }

    public int getCantidadRegistros() {
        return cantidadRegistros;
    }

    public NivelPatrocinio getNivelPatrocinio() {
        return nivelPatrocinio;
    }

    public DTTipoRegistro getTipoRegistro() {
        return tipoRegistro;
    }

    public DTEdicion getEdicion() {
        return edicion;
    }

    public DTInstitucion getInstitucion() {
        return institucion;
    }

    public ArrayList<DTRegistro> getRegistros() {
        return registros;
    }

    // Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta.toString();
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public void setCantidadRegistros(int cantidadRegistros) {
        this.cantidadRegistros = cantidadRegistros;
    }

    public void setNivelPatrocinio(NivelPatrocinio nivelPatrocinio) {
        this.nivelPatrocinio = nivelPatrocinio;
    }

    public void setTipoRegistro(DTTipoRegistro tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public void setEdicion(DTEdicion edicion) {
        this.edicion = edicion;
    }

    public void setInstitucion(DTInstitucion institucion) {
        this.institucion = institucion;
    }

    public void setRegistros(ArrayList<DTRegistro> registros) {
        this.registros = registros;
    }

}
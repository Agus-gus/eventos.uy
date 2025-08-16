package logica;

import logica.enums.NivelPatrocinio;
import logica.datatypes.DTPatrocinio;

import java.time.LocalDate;
import java.util.Map;

import logica.enums.NivelPatrocinio;

public class Patrocinio {

    private String codigo;
    private LocalDate fecha;
    private float monto;
    private int cantidadRegistros;
    private NivelPatrocinio nivel;
    private Institucion institucion;
    private Edicion edicion;
    private Map<String, Registro> registros;
    private TipoRegistro tiposRegistro;

    public Map<String, Registro> getRegistros() {
        return this.registros;
    }


    public TipoRegistro getTipoDeRegistro() {
        return this.tiposRegistro;
    }

    public Edicion getEdicion() {
        return this.edicion;
    }

    public Institucion getInstitucion() {
        return this.institucion;
    }

    public NivelPatrocinio getNivel() {
        return this.nivel;
    }

    public int getCant_reg() {
        return this.cantidadRegistros;
    }

    public float getMonto() {
        return this.monto;
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setRegistros(Map<String, Registro> registros) {
        this.registros = registros;
    }

    public void setTipoDeRegistro(TipoRegistro tiposRegistro) {
        this.tiposRegistro = tiposRegistro;
    }

    public void setEdicion(Edicion edicion) {
        this.edicion = edicion;
    }

    public void setInstitucion(Institucion institucion) {
        this.institucion = institucion;
    }

    public void setNivel(NivelPatrocinio nivel) {
        this.nivel = nivel;
    }

    public void setCant_reg(int cantidadRegistros) {
        this.cantidadRegistros = cantidadRegistros;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public DTPatrocinio getDT() {
    }
}

package logica;

import java.time.LocalDate;

import logica.datatypes.DTRegistro;


public class Registro {

    private String nombreInstitucion;
    private String codigo;
    private LocalDate fechaAlta;
    private float costo;

    // Identificador?
    private Asistente asistente;
    private Edicion edicion;

    private TipoRegistro tipoRegistro;
    private Patrocinio patrocinio;

    public Registro(
            String nombreInstitucion,
            String codigo,
            LocalDate fechaAlta,
            float costo,
            Asistente asistente,
            Edicion edicion,
            TipoRegistro tipoRegistro,
            Patrocinio patrocinio) {
        this.nombreInstitucion = nombreInstitucion;
        this.codigo = codigo;
        this.fechaAlta = fechaAlta;
        this.costo = costo;
        this.asistente = asistente;
        this.edicion = edicion;
        this.tipoRegistro = tipoRegistro;
        this.patrocinio = patrocinio;
    }

    public Edicion getEdicion() {
        return this.edicion;
    }

    public Asistente getAsistente() {
        return this.asistente;
    }

    public float getCosto() {
        return this.costo;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public TipoRegistro getTipoRegistro() {
        return this.tipoRegistro;
    }

    public String getInstitucion() {
        return this.nombreInstitucion;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombreEdicion() {
        return this.edicion.getNombre();
    }

    public Patrocinio getPatrocinio() {
        return this.patrocinio;
    }

    public DTRegistro getDT() {
        DTRegistro ret = new DTRegistro();
        ret.setFechaAlta(fechaAlta);
        ret.setCosto(costo);
        ret.setAsistente(asistente.getDT().getNickname());
        ret.setEdicion(edicion.getDT().getNombre());
        ret.setTipoRegistro(tipoRegistro.getDT().getNombre());
        ret.setCodigo(codigo);
        ret.setNombreInstitucion(nombreInstitucion);

        return ret;
    }
}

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
    
    private boolean asistencia;

    public Registro(DTRegistro registro) {
        this.nombreInstitucion = registro.getNombreInstitucion();
        this.codigo = registro.getCodigo();
        this.fechaAlta = registro.getFechaReg();
        this.costo = registro.getCosto();
        this.asistencia = registro.getAsistencia();

        ManejadorUsuarios mUs = ManejadorUsuarios.getInstancia();
        ManejadorEventos mEv = ManejadorEventos.getInstancia();

        this.asistente = mUs.getAsistente(registro.getAsistente());
        this.edicion = mEv.getEdicion(registro.getEdicion());
        this.tipoRegistro = this.edicion.getTipoRegistroObj(registro.getTipoRegistro());
        this.patrocinio = this.tipoRegistro.getPatrocinio(registro.getNombreInstitucion());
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

    public boolean getAsistencia() {
        return this.asistencia;
    }
    
    public void setAsistencia(boolean asistencia) {
    	this.asistencia = asistencia;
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
        ret.setAsistencia(asistencia);

        return ret;
    }
}

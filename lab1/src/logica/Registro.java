package logica;

import java.time.LocalDate;

import logica.datatypes.DTRegistro;

public class Registro {

    private LocalDate fechaAlta;
    private float costo;
    private Asistente asist;
    private Edicion edicion;
    private TipoRegistro tipoRegistro;
    private String nombreInstitucion;
    private String codigo;

    public Edicion getEdicion() {
        return this.edicion;
    }

    public void setEdicion(Edicion edicion) {
        this.edicion = edicion;
    }

    public Asistente getAsist() {
        return this.asist;
    }

    public void setAsist(Asistente asist) {
        this.asist = asist;
    }

    public float getCosto() {
        return this.costo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
    
    public TipoRegistro getTipoRegistro() {
        return this.tipoRegistro;
    }

    public void setTipoRegistro(TipoRegistro tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public String getInstitucion() {
    	return nombreInstitucion;
    }
    
    public void setInstitucion(String nombreInstitucion) {
    	this.nombreInstitucion = nombreInstitucion;
    }
    
    public String getCodigo() {
    	return codigo;
    }
    
    public void setCOdigo(String codigo) {
    	this.codigo = codigo;
    }
    public String getNombreEdicion() {
		return edicion.getNombre();	
    }
    
    public DTRegistro getDT() {
    	DTRegistro ret = new DTRegistro();
    	ret.setFechaAlta(fechaAlta);
    	ret.setCosto(costo);
    	ret.setAsistente(asist.getDT());
    	ret.setEdicion(edicion.getDT());
    	ret.setTipoRegistro(tipoRegistro.getDT());
    	ret.setCodigo(codigo);
    	ret.setNombreInstitucion(nombreInstitucion);
    	
    	return ret;
    }
}

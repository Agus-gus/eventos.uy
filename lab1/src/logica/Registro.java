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

    public Asistente getAsist() {
        return this.asist;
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
    	return nombreInstitucion;
    }
    
    public String getCodigo() {
    	return codigo;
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

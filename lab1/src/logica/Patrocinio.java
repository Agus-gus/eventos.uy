package logica;

import logica.enums.NivelPatrocinio;
import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTRegistro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class Patrocinio {

    private String codigo;
    private LocalDate fechaAlta;
    private float monto;
    private int cantidadRegistros;
    private NivelPatrocinio nivelPatrocinio;
    private Institucion institucion;
    private Edicion edicion;
    private Map<String, Registro> registros;
    private TipoRegistro tipoRegistro;

    public Map<String, Registro> getRegistros() {
        return this.registros;
    }


    public TipoRegistro getTipoDeRegistro() {
        return this.tipoRegistro;
    }

    public Edicion getEdicion() {
        return this.edicion;
    }

    public Institucion getInstitucion() {
        return this.institucion;
    }

    public NivelPatrocinio getNivel() {
        return this.nivelPatrocinio;
    }

    public int getCant_reg() {
        return this.cantidadRegistros;
    }

    public float getMonto() {
        return this.monto;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setRegistros(Map<String, Registro> registros) {
        this.registros = registros;
    }

    public void setTipoDeRegistro(TipoRegistro tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public void setEdicion(Edicion edicion) {
        this.edicion = edicion;
    }

    public void setInstitucion(Institucion institucion) {
        this.institucion = institucion;
    }

    public void setNivel(NivelPatrocinio nivelPatrocinio) {
        this.nivelPatrocinio = nivelPatrocinio;
    }

    public void setCant_reg(int cantidadRegistros) {
        this.cantidadRegistros = cantidadRegistros;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public DTPatrocinio getDT() {
    	DTPatrocinio ret = new DTPatrocinio();
    	ret.setCodigo(codigo);
    	ret.setFechaAlta(fechaAlta);
    	ret.setMonto(monto);
    	ret.setCantidadRegistros(cantidadRegistros);
    	ret.setNivelPatrocinio(nivelPatrocinio);
    	ret.setTipoRegistro(tipoRegistro.getDT());
    	ret.setEdicion(edicion.getDT());
    	ret.setInstitucion(institucion.getDT());
		ArrayList<DTRegistro> listRegistros = new ArrayList<>();
		for (Registro registro : this.registros.values()) {
			listRegistros.add(registro.getDT());
		}
    	ret.setRegistros(listRegistros);
    	
    	return ret;
    }
}

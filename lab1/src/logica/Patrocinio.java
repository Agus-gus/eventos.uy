package logica;

import logica.enums.NivelPatrocinio;
import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import logica.ManejadorUsuarios;
import logica.ManejadorEventos;

public class Patrocinio {

    private Edicion edicion;
    private Institucion institucion;
    private NivelPatrocinio nivelPatrocinio;
    private float monto;
    private TipoRegistro tipoRegistro;
    private int cantidadRegistros;
    private String codigo;
    private LocalDate fechaAlta;

    private Map<String, Registro> registros; // KEY: nickname del asistente

    public Patrocinio(DTPatrocinio dtPatrocinio) {
        ManejadorUsuarios mU = ManejadorUsuarios.getInstancia();
        ManejadorEventos mE = ManejadorEventos.getInstancia();

        this.edicion = mE.getEdicion(dtPatrocinio.getEdicion());
        this.institucion = mU.getInstitucion(dtPatrocinio.getInstitucion());
        this.tipoRegistro = this.edicion
                .getTipoRegistroObj(dtPatrocinio.getTipoRegistro());

        this.nivelPatrocinio = dtPatrocinio.getNivelPatrocinio();
        this.monto = dtPatrocinio.getMonto();

        this.cantidadRegistros = dtPatrocinio.getCantidadRegistros();
        this.codigo = dtPatrocinio.getCodigo();
        this.fechaAlta = dtPatrocinio.getFechaAlta();
        this.registros = new HashMap<String, Registro>();
    }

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

    public DTPatrocinio getDT() {
        DTPatrocinio ret = new DTPatrocinio();
        ret.setCodigo(codigo);
        ret.setFechaAlta(fechaAlta);
        ret.setMonto(monto);
        ret.setCantidadRegistros(cantidadRegistros);
        ret.setNivelPatrocinio(nivelPatrocinio);
        ret.setTipoRegistro(tipoRegistro.getNombre());
        ret.setEdicion(edicion.getNombre());
        ret.setInstitucion(institucion.getNombre());
        ArrayList<DTRegistro> listRegistros = new ArrayList<>();
        for (Registro registro : this.registros.values())
            listRegistros.add(registro.getDT());

        ret.setRegistros(listRegistros);

        return ret;
    }

    public void addRegistro(Registro registro) {
        String nickAsistente = registro.getAsistente().getNickname();
        this.registros.put(nickAsistente, registro);
    }
}

package logica;

import logica.enums.NivelPatrocinio;
import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTRegistro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class Patrocinio {

    private int cantidadRegistros;
    private String codigo;
    private LocalDate fechaAlta;
    private NivelPatrocinio nivelPatrocinio;
    private float monto;

    private Edicion edicion;
    private Institucion institucion;
    private TipoRegistro tipoRegistro;

    private Map<String, Registro> registros; // TODO: Que poronga de key tiene esto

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
        ret.setTipoRegistro(tipoRegistro.getDT());
        ret.setEdicion(edicion.getDT());
        ret.setInstitucion(institucion.getDT());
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

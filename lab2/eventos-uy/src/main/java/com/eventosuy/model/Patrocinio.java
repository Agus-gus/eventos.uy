package com.eventosuy.model;

import com.eventosuy.model.enums.NivelPatrocinio;
import com.eventosuy.model.datatypes.DTPatrocinio;
import com.eventosuy.model.datatypes.DTRegistro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Patrocinio {

    private float monto;
    private int cantidadRegistros;
    private String codigo;
    private LocalDate fechaAlta;
    private NivelPatrocinio nivelPatrocinio;

    private Edicion edicion;
    private Institucion institucion;
    private TipoRegistro tipoRegistro;

    private Map<String, Registro> registros; // KEY: nickname del asistente

    public Patrocinio(DTPatrocinio dtPatrocinio) {
        ManejadorUsuarios mUS = ManejadorUsuarios.getInstancia();
        ManejadorEventos mEV = ManejadorEventos.getInstancia();

        this.edicion = mEV.getEdicion(dtPatrocinio.getEdicion());
        this.institucion = mUS.getInstitucion(dtPatrocinio.getInstitucion());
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

    public int getCantReg() {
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
        List<DTRegistro> listRegistros = new ArrayList<>();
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

package logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTTipoRegistro;

public class Edicion {

    private String ciudad;
    private String nombre;
    private String pais;
    private String sigla;
    private LocalDate fechaAlta;
    private LocalDate fechaFin;
    private LocalDate fechaInicio;

    private Evento evento;
    private Organizador organizador;

    private Map<String, Asistente> asistentes;       // KEY: nickname del asistente
    private Map<String, Institucion> patrocinadores; // KEY: nombre de la institucion
    private Map<String, TipoRegistro> tiposRegistro; // KEY: nombre del tipo de registro

    public Edicion(DTEdicion edicion) {
        this.nombre = edicion.getNombre();
        this.sigla = edicion.getSigla();
        this.fechaInicio = LocalDate.parse(edicion.getFechaInicio());
        this.fechaFin = LocalDate.parse(edicion.getFechaFin());
        this.fechaAlta = LocalDate.parse(edicion.getFechaAlta());
        this.ciudad = edicion.getCiudad();
        this.pais = edicion.getPais();

        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        ManejadorUsuarios mUsuarios = ManejadorUsuarios.getInstancia();
        this.organizador = mUsuarios.getOrganizador(edicion.getOrganizador());
        this.evento = mEventos.getEvento(edicion.getEvento());

        this.patrocinadores = new HashMap<String, Institucion>();
        this.tiposRegistro = new HashMap<String, TipoRegistro>();
        this.asistentes = new HashMap<String, Asistente>();
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public Map<String, TipoRegistro> getTiposDeRegistro() {
        return this.tiposRegistro;
    }

    public Map<String, Asistente> getAsistentes() {
        return this.asistentes;
    }

    public Map<String, Institucion> getPatrocinadores() {
        return this.patrocinadores;
    }

    public Evento getEvento() {
        return this.evento;
    }

    public Organizador getOrganizador() {
        return this.organizador;
    }

    public String getPais() {
        return this.pais;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public LocalDate getFin() {
        return this.fechaFin;
    }

    public LocalDate getInicio() {
        return this.fechaInicio;
    }

    public String getSigla() {
        return this.sigla;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setTiposDeRegegistros(Map<String, TipoRegistro> tiposRegistro) {
        this.tiposRegistro = tiposRegistro;
    }

    public void getAsistentes(Map<String, Asistente> asistentes) {
        this.asistentes = asistentes;
    }

    public void setPatrocinadores(Map<String, Institucion> patrocinadores) {
        this.patrocinadores = patrocinadores;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public void setOrganizador(Organizador organizador) {
        this.organizador = organizador;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setFin(LocalDate fin) {
        this.fechaFin = fin;
    }

    public void setInicio(LocalDate inicio) {
        this.fechaInicio = inicio;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public DTEdicion getDT() {
        DTEdicion dtEdicion = new DTEdicion();

        dtEdicion.setNombre(this.nombre);
        dtEdicion.setSigla(this.sigla);
        dtEdicion.setFechaInicio(this.fechaInicio);
        dtEdicion.setFechaFin(this.fechaFin);
        dtEdicion.setFechaAlta(this.fechaAlta);
        dtEdicion.setCiudad(this.ciudad);
        dtEdicion.setPais(this.pais);
        dtEdicion.setOrganizador(this.organizador.getNickname());

        List<String> tiposRegistro = new ArrayList<String>();
        for (String tipoReg : this.tiposRegistro.keySet())
            tiposRegistro.add(tipoReg);
        dtEdicion.setTiposRegistro(tiposRegistro);

        List<String> registros = new ArrayList<String>();
        for (String registro : this.asistentes.keySet())
            registros.add(registro);
        dtEdicion.setRegistros(registros);

        List<String> patrocinios = new ArrayList<String>();
        for (String patrocinio : this.patrocinadores.keySet())
            patrocinios.add(patrocinio);
        dtEdicion.setPatrocinios(patrocinios);

        return dtEdicion;
    }

    public void addTipoRegistro(TipoRegistro tipoRegistro) {
        this.tiposRegistro.put(tipoRegistro.getNombre(), tipoRegistro);
        tipoRegistro.setEdicion(this);
    }

    public DTTipoRegistro getTipoRegistro(String tipoRegistro) {
        return this.tiposRegistro.get(tipoRegistro).getDT();
    }
}

package logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTTipoRegistro;
import logica.enums.EstadoEdicion;

public class Edicion {

    private String ciudad;
    private String nombre;
    private String pais;
    private String sigla;
    private LocalDate fechaAlta;
    private LocalDate fechaFin;
    private LocalDate fechaInicio;
    private String image;
    private String video;
    private EstadoEdicion estado;

    private Evento evento;
    private Organizador organizador;

    private Map<String, Registro> registros;         // KEY: nickname del asistente
    private Map<String, Patrocinio> patrocinios;     // KEY: nombre de la institucion + nombre del tipoRegistro
    private Map<String, TipoRegistro> tiposRegistro; // KEY: nombre del tipo de registro

    public Edicion(DTEdicion edicion) {
        this.nombre = edicion.getNombre();
        this.sigla = edicion.getSigla();
        this.fechaInicio = LocalDate.parse(edicion.getFechaInicio());
        this.fechaFin = LocalDate.parse(edicion.getFechaFin());
        this.fechaAlta = LocalDate.parse(edicion.getFechaAlta());
        this.ciudad = edicion.getCiudad();
        this.pais = edicion.getPais();
        this.image = edicion.getImage();
        this.video = edicion.getVideo();
        this.estado = EstadoEdicion.parseString(edicion.getEstado());

        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        ManejadorUsuarios mUsuarios = ManejadorUsuarios.getInstancia();
        this.organizador = mUsuarios.getOrganizador(edicion.getOrganizador());
        this.evento = mEventos.getEvento(edicion.getEvento());

        this.patrocinios = new HashMap<String, Patrocinio>();
        this.tiposRegistro = new HashMap<String, TipoRegistro>();
        this.registros = new HashMap<String, Registro>();
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public Map<String, TipoRegistro> getTiposDeRegistro() {
        return this.tiposRegistro;
    }

    public Map<String, Registro> getRegistros() {
        return this.registros;
    }

    public Map<String, Patrocinio> getPatrocinios() {
        return this.patrocinios;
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

    public String getImage() {
        return this.image;
    }

    public String getVideo() {
        return this.video;
    }

    public DTTipoRegistro getTipoRegistro(String tipoRegistro) {
        TipoRegistro tRegistro =  this.tiposRegistro.get(tipoRegistro);

        return tRegistro != null ? tRegistro.getDT() : null;
    }

    public TipoRegistro getTipoRegistroObj(String tipoRegistro) {
        return this.tiposRegistro.get(tipoRegistro);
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
        dtEdicion.setEvento(this.evento.getNombre());
        dtEdicion.setOrganizador(this.organizador.getNickname());
        dtEdicion.setImage(this.image);
        dtEdicion.setEstado(this.estado.toString());

        List<String> tiposRegistro = new ArrayList<String>();
        for (String tipoReg : this.tiposRegistro.keySet())
            tiposRegistro.add(tipoReg);
        dtEdicion.setTiposRegistro(tiposRegistro);

        List<String> registros = new ArrayList<String>();
        for (String asistente : this.registros.keySet())
            registros.add(asistente);

        dtEdicion.setRegistros(registros);

        List<String> patrocinios = new ArrayList<String>();
        for (String patrocinio : this.patrocinios.keySet())
            patrocinios.add(patrocinio);
        dtEdicion.setPatrocinios(patrocinios);

        return dtEdicion;
    }

    public void addTipoRegistro(TipoRegistro tipoRegistro) {
        this.tiposRegistro.put(tipoRegistro.getNombre(), tipoRegistro);
        tipoRegistro.setEdicion(this);
    }

    public void addRegistro(Registro registro) {
        String nickname = registro.getAsistente().getNickname();
        this.registros.put(nickname, registro);
    }

    public void addPatricinio(Patrocinio patrocinio) {
        String institucion = patrocinio.getInstitucion().getNombre();
        String tipoRegistro = patrocinio.getTipoDeRegistro().getNombre();

        this.patrocinios.put(institucion + "-" + tipoRegistro, patrocinio);
    }

	public void setEstado(EstadoEdicion estado_edicion) {
		this.estado = estado_edicion;
	}
}

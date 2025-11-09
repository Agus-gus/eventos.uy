package logica.datatypes;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import logica.enums.EstadoEdicion;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEdicion {

    private String nombre;
    private String sigla;
    private String fechaInicio;
    private String fechaFin;
    private String fechaAlta;
    private String ciudad;
    private String pais;
    private String organizador;
    private String evento;
    private String image;
    private String video;
    private EstadoEdicion estado;

    private ArrayList<String> tiposRegistro;
    private ArrayList<String> registros; // nicks de los asistentes registrados
    private ArrayList<String> patrocinios;

    // Creadores
    public DTEdicion() {
        // Constructor vacío
    }

    // Getters
    public String getEvento() {
        return this.evento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSigla() {
        return sigla;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getPais() {
        return pais;
    }

    public String getOrganizador() {
        return organizador;
    }

    public List<String> getTiposRegistro() {
        return this.tiposRegistro;
    }

    public List<String> getRegistros() {
        return this.registros;
    }

    public List<String> getPatrocinios() {
        return this.patrocinios;
    }

    public String getImage() {
        return this.image;
    }
    
    public String getVideo() {
        return video;
    }

    public String getEstado() {
    	return this.estado.toString();
    }

    // Setters
    public void setEvento(String evento) {
        this.evento = evento;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio.toString();
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin.toString();
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta.toString();
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public void setTiposRegistro(List<String> tiposRegistro) {
        this.tiposRegistro = (ArrayList<String>) tiposRegistro;
    }

    public void setRegistros(List<String> registros) {
        this.registros = (ArrayList<String>) registros;
    }

    public void setPatrocinios(List<String> patrocinios) {
        this.patrocinios = (ArrayList<String>) patrocinios;
    }

    public void setImage(String image) {
        this.image = image;
    }
    
    public void setVideo(String video) {
        this.video = video;
    }
    
    public void setEstado(String estado) {
    	this.estado = EstadoEdicion.parseString(estado);
    }
}

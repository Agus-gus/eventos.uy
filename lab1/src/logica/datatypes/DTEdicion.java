package logica.datatypes;

import java.time.LocalDate;

public class DTEdicion {

    private String nombre;
    private String sigla;
    private String fechaInicio;
    private String fechaFin;
    private String fechaAlta;
    private String Ciudad;
    private String pais;
    private String organizador;
    private String evento;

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

    public LocalDate getFechaInicio() {
        return LocalDate.parse(fechaInicio);
    }

    public LocalDate getFechaFin() {
        return LocalDate.parse(fechaFin);
    }

    public LocalDate getFechaAlta() {
        return LocalDate.parse(fechaAlta);
    }

    public String getCiudad() {
        return Ciudad;
    }

    public String getPais() {
        return pais;
    }

    public String getOrganizador() {
        return organizador;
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
        Ciudad = ciudad;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

}

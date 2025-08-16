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
    private DTOrganizador organizador;

    // Creadores
    public DTEdicion() {
        // Constructor vacío
    }

    public DTEdicion(String nombre, String sigla, LocalDate fechaInicio, LocalDate fechaFin, LocalDate fechaAlta,
            String ciudad, String pais, DTOrganizador organizador) {
        this.nombre = nombre;
        this.sigla = sigla;
        this.fechaInicio = fechaInicio.toString();
        this.fechaFin = fechaFin.toString();
        this.fechaAlta = fechaAlta.toString();
        this.Ciudad = ciudad;
        this.pais = pais;
        this.organizador = organizador;
    }

    // Getters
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

    public DTOrganizador getOrganizador() {
        return organizador;
    }

    // Setters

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

    public void setOrganizador(DTOrganizador organizador) {
        this.organizador = organizador;
    }

}

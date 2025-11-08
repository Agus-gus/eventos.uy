package logica.datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEvento {

    private String nombre;
    private String descripcion;
    private String sigla;
    private String fechaAlta;
    private String image;
    private ArrayList<String> categorias;
    private ArrayList<String> ediciones;
    private Boolean finalizado;
    private Integer visitas;

	// Creadores
    public DTEvento() {
        // Constructor vacío
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getSigla() {
        return sigla;
    }

    public LocalDate getFechaAlta() {
        return LocalDate.parse(fechaAlta);
    }

    public List<String> getEdiciones() {
        return this.ediciones;
    }

    public List<String> getCategorias() {
        return this.categorias;
    }

    public String getImage() {
        return this.image;
    }

    public Boolean isFinalizado() {
        return this.finalizado;
    }

    public Integer getVisitas() {
		return visitas;
	}

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta.toString();
    }

    public void setEdiciones(List<String> ediciones) {
        this.ediciones = (ArrayList<String>) ediciones;
    }

    public void setCategorias(List<String> categorias) {
        this.categorias = (ArrayList<String>) categorias;
    }
    
    public void addCategoria(String categoria) {
        this.categorias.add(categoria);
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

	public void setVisitas(Integer visitas) {
		this.visitas = visitas;
	}
}
package logica;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import logica.datatypes.DTEvento;

public class Evento {

    private String nombre;
    private String sigla;
    private String descripcion;
    private LocalDate fechaAlta;
    private String image;
    private List<Categoria> categorias;
    private Map<String, Edicion> ediciones;
    private Boolean finalizado;
    private Integer visitas;

	public Evento(DTEvento dtEvento) {
        ManejadorEventos MEV = ManejadorEventos.getInstancia();
        this.nombre = dtEvento.getNombre();
        this.sigla = dtEvento.getSigla();
        this.descripcion = dtEvento.getDescripcion();
        this.fechaAlta = dtEvento.getFechaAlta();
        this.categorias = new ArrayList<>();

        this.visitas = dtEvento.getVisitas();

        if (dtEvento.getImage() != null)
			this.image = dtEvento.getImage();
        else
        	this.image = "placeholder.jpg";

        for (String nomCategoria : dtEvento.getCategorias()) {
            Categoria categoria = MEV.getCategoria(nomCategoria);
            if (categoria != null) {
                this.categorias.add(categoria);
            }
        }
        this.ediciones = new HashMap<>();
        this.finalizado = false;
    }

    public List<Categoria> getCat() {
        return this.categorias;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public String getDescripcion() {
        return this.descripcion;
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

    public Boolean getFinalizado() {
        return finalizado;
    }

    public Integer getVisitas() {
		return visitas;
	}

    public DTEvento getDT() {
        DTEvento dte = new DTEvento();
        dte.setNombre(nombre);
        dte.setDescripcion(descripcion);
        dte.setSigla(sigla);
        dte.setFechaAlta(fechaAlta);
        dte.setImage(image);
        List<String> listEdiciones = new ArrayList<String>();
        for (Edicion edicion : ediciones.values()) {
        	listEdiciones.add(edicion.getNombre());
        }
        dte.setEdiciones(listEdiciones);
        List<String> listCategorias = new ArrayList<String>();
        for (Categoria categoria : categorias) {
        	listCategorias.add(categoria.getNombre());
        }
        dte.setCategorias(listCategorias);
        dte.setFinalizado(finalizado);

        return dte;
    }
    
    public void addEdicion(Edicion edicion) {
    	this.ediciones.put(edicion.getNombre(), edicion);
    }

    public void setFinalizado(Boolean finalizado) {
    	this.finalizado = finalizado;
    }
    
	public void visitar() {
		this.visitas++;
	}
    
}

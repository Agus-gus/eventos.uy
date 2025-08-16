package logica.datatypes;

public class DTCategoria {

    private String nombre;
    
    // Creadores
    public DTCategoria() {  
        // Constructor vacío
    }

    public DTCategoria(String nombre) {
        this.nombre = nombre;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

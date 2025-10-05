package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class InstitucionYaExiste extends Exception {

    public InstitucionYaExiste(String nombre) {
        super("Ya existe una institución con nombre: " + nombre);
    }
}

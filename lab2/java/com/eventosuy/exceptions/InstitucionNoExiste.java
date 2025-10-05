package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class InstitucionNoExiste extends Exception {

    public InstitucionNoExiste(String nombre) {
        super("No existe una institucion con nombre: " + nombre);
    }
}

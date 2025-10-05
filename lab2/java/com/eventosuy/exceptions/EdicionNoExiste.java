package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class EdicionNoExiste extends Exception {

    public EdicionNoExiste(String nombre) {
        super("No existe una edicion con nombre " + nombre);
    }
}
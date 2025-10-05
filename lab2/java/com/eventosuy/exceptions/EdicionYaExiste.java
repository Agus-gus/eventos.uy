package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class EdicionYaExiste extends Exception {

    public EdicionYaExiste(String nombre, String evento) {
        super("Ya exsiste una edicion del evento "
                + evento
                + " con nombre "
                + nombre);
    }
}

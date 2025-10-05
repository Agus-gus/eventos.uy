package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class EventoYaExiste extends Exception {

    public EventoYaExiste(String nombre) {
        super("Ya existe un evento con nombre " + nombre);
    }
}

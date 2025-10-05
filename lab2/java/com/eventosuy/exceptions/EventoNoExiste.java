package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class EventoNoExiste extends Exception {

    public EventoNoExiste(String nombre) {
        super("No existe un evento con nombre " + nombre);
    }
}

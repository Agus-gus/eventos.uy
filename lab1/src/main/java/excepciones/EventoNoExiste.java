package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EventoNoExiste")
public class EventoNoExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public EventoNoExiste(String nombre) {
        super("No existe un evento con nombre " + nombre);
    }
}

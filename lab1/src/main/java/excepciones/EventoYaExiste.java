package excepciones;
import jakarta.xml.ws.WebFault;

@WebFault(name = "EventoYaExiste")
public class EventoYaExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public EventoYaExiste(String nombre) {
        super("Ya existe un evento con nombre " + nombre);
    }
}

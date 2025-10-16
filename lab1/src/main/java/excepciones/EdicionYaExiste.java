package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EdicionYaExiste")
public class EdicionYaExiste extends Exception {
    private static final long serialVersionUID = 1L;
    public EdicionYaExiste(String nombre, String evento) {
        super("Ya exsiste una edicion del evento "
                + evento
                + " con nombre "
                + nombre);
    }
}

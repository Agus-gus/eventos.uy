package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "RegistroYaExiste")
public class RegistroYaExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public RegistroYaExiste(String nomEdicion, String nickAsistente) {
        super("El registro para la edicion "
                + nomEdicion
                + " y el asistente "
                + nickAsistente
                + " ya existe.");
    }
}

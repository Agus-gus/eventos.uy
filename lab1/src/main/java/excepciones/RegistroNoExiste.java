package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "RegistroNoExiste")
public class RegistroNoExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public RegistroNoExiste(String nomEdicion, String nickAsistente) {
        super("El registro para la edicion "
                + nomEdicion
                + " y el asistente "
                + nickAsistente
                + " no existe.");
    }
}
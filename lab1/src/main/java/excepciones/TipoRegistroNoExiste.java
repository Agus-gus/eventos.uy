package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "TipoRegistroNoExiste")
public class TipoRegistroNoExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public TipoRegistroNoExiste(String nombre) {
        super("No existe un TipoRegistro con nombre " + nombre);
    }
}

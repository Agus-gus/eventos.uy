package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "TipoRegistroYaExiste")
public class TipoRegistroYaExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public TipoRegistroYaExiste(String nombre) {
        super("Ya existe un tipo de registro con nombre " + nombre);
    }
}

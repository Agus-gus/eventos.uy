package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EdicionNoExiste")
public class EdicionNoExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public EdicionNoExiste(String nombre) {
        super("No existe una edicion con nombre " + nombre);
    }
}
package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "YaExistePatrocinio")
public class YaExistePatrocinio extends Exception {
    private static final long serialVersionUID = 1L;
    public YaExistePatrocinio(String edicion) {
        super("Ya existe un patrocinio de la institución para la edición " + edicion);
    }

}
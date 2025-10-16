package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "InstitucionYaExiste")
public class InstitucionYaExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public InstitucionYaExiste(String nombre) {
        super("Ya existe una institución con nombre: " + nombre);
    }
}

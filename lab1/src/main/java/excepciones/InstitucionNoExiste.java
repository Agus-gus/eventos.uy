package excepciones;
import jakarta.xml.ws.WebFault;

@WebFault(name = "InstitucionNoExiste")
public class InstitucionNoExiste extends Exception {
    private static final long serialVersionUID = 1L;
    public InstitucionNoExiste(String nombre) {
        super("No existe una institucion con nombre: " + nombre);
    }
}

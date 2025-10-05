package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class TipoRegistroYaExiste extends Exception {

    public TipoRegistroYaExiste(String nombre) {
        super("Ya existe un tipo de registro con nombre " + nombre);
    }
}

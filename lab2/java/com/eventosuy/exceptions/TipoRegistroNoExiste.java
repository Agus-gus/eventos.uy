package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class TipoRegistroNoExiste extends Exception {

    public TipoRegistroNoExiste(String nombre) {
        super("No existe un TipoRegistro con nombre " + nombre);
    }
}

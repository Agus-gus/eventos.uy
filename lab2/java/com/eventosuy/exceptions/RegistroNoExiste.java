package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class RegistroNoExiste extends Exception {

    public RegistroNoExiste(String nomEdicion, String nickAsistente) {
        super("El registro para la edicion "
                + nomEdicion
                + " y el asistente "
                + nickAsistente
                + " no existe.");
    }
}
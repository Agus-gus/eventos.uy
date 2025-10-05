package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class AsistenteNoExiste extends Exception {

    public AsistenteNoExiste(String nickAsistente) {
        super("El asistente con nickname "
                + nickAsistente
                + " no existe.");
    }
}

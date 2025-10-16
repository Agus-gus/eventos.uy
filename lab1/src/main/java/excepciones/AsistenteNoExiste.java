package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "AsistenteNoExiste")
public class AsistenteNoExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public AsistenteNoExiste(String nickAsistente) {
        super("El asistente con nickname " + nickAsistente + " no existe.");
    }
}
package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "UsuarioNoExiste")
public class UsuarioNoExiste extends Exception {
    private static final long serialVersionUID = 1L;
    public UsuarioNoExiste(String nickname) {
        super("No existe un usuario con nickname: " + nickname);
    }
}

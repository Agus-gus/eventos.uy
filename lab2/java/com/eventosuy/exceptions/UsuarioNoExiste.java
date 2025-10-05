package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class UsuarioNoExiste extends Exception {

    public UsuarioNoExiste(String nickname) {
        super("No existe un usuario con nickname: " + nickname);
    }
}

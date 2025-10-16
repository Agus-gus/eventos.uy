package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "UsuarioNicknameRepetido")
public class UsuarioNicknameRepetido extends Exception {

    private static final long serialVersionUID = 1L;

    public UsuarioNicknameRepetido(String nicknameRepetido) {
        super("Ya existe un usuario con  nickname: " + nicknameRepetido);
    }

}

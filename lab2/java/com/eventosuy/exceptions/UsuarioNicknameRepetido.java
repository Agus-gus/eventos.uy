package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class UsuarioNicknameRepetido extends Exception {

    public UsuarioNicknameRepetido(String nicknameRepetido) {
        super("Ya existe un usuario con  nickname: " + nicknameRepetido);
    }

}

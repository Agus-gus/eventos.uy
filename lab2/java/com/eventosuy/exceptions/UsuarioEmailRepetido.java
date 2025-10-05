package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class UsuarioEmailRepetido extends Exception {

    public UsuarioEmailRepetido(String emailRepetido) {
        super("Ya existe un usuario con  email : " + emailRepetido);
    }

}

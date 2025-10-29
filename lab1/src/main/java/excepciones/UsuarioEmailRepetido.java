package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "UsuarioEmailRepetido")
public class UsuarioEmailRepetido extends Exception {

    private static final long serialVersionUID = 1L;

    public UsuarioEmailRepetido(String emailRepetido) {
        super("Ya existe un usuario con  email : " + emailRepetido);
    }

}

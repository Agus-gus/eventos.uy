package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class OrganizadorNoExiste extends Exception {

    public OrganizadorNoExiste(String nickname) {
        super("No existe un organizador con nickname: " + nickname);
    }
}

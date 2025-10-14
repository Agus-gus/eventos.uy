package excepciones;

@SuppressWarnings("serial")
public class OrganizadorNoExiste extends Exception {

    public OrganizadorNoExiste(String nickname) {
        super("No existe un organizador con nickname: " + nickname);
    }
}

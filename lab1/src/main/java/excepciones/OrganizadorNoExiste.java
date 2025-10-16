package excepciones;
import jakarta.xml.ws.WebFault;

@WebFault(name = "OrganizadorNoExiste")
public class OrganizadorNoExiste extends Exception {
    private static final long serialVersionUID = 1L;

    public OrganizadorNoExiste(String nickname) {
        super("No existe un organizador con nickname: " + nickname);
    }
}

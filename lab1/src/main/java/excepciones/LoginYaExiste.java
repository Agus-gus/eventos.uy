package excepciones;
import jakarta.xml.ws.WebFault;

@WebFault(name = "LoginYaExiste")
public class LoginYaExiste extends Exception {
	private static final long serialVersionUID = 1L;
	public LoginYaExiste(String mensaje) {
		super(mensaje);
	}
}

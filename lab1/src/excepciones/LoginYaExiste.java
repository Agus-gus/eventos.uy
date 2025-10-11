package excepciones;

public class LoginYaExiste extends Exception {

	public LoginYaExiste(String mensaje) {
		super(mensaje);
	}
}

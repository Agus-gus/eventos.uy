package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EstadoNoExiste")
public class EstadoNoExiste extends Exception {
	private static final long serialVersionUID = 1L;
	public EstadoNoExiste(String estado) {
		super("El estado de edicion " + estado + " no existe.");
	}
}

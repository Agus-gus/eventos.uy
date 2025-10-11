package excepciones;

public class EstadoNoExiste extends Exception {

	public EstadoNoExiste(String estado) {
		super("El estado de edicion " + estado + " no existe.");
	}
}

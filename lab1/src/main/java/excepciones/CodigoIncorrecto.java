package excepciones;
import jakarta.xml.ws.WebFault;

@WebFault(name = "CodigoIncorrecto")
public class CodigoIncorrecto extends Exception {

	private static final long serialVersionUID = 1L;

	public CodigoIncorrecto(String tipo_registro, String codigo) {
		super("El tipo de registro " + tipo_registro + " no tiene un patrocinio asociado al codigo " + codigo);
	}
}

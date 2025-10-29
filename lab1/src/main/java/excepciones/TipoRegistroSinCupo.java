package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "TipoRegistroSinCupo")
public class TipoRegistroSinCupo extends Exception {
	private static final long serialVersionUID = 1L;
	public TipoRegistroSinCupo(String edicion, String tipoRegistro) {
		super("Se ha alcanzado el cupo para el tipo de registro " + tipoRegistro + " de la edicion " + edicion + ".");
	}
}

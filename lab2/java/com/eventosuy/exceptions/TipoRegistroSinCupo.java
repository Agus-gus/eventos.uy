package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class TipoRegistroSinCupo extends Exception {
	public TipoRegistroSinCupo(String edicion, String tipoRegistro) {
		super("Se ha alcanzado el cupo para el tipo de registro " + tipoRegistro + " de la edicion " + edicion + ".");
	}
}

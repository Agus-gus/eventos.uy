package excepciones;

@SuppressWarnings("serial")
public class PatrocinioNoExiste extends Exception {

	public PatrocinioNoExiste(String nomEdicion, String nomPatrocinio) {
		super("El patrocinio " + nomPatrocinio + " de la edicion " + nomEdicion + " no existe.");
	}
}

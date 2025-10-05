package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class CategoriaYaExiste extends Exception {

	public CategoriaYaExiste(String nomCategoria) {
		super("La categoria con nombre " + nomCategoria + " ya existe.");
	}
}

package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "CategoriaYaExiste")
public class CategoriaYaExiste extends Exception {

    private static final long serialVersionUID = 1L;
	
	public CategoriaYaExiste(String nomCategoria) {
		super("La categoria con nombre " + nomCategoria + " ya existe.");
	}
}

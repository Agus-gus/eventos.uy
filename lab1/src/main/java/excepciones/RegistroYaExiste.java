package excepciones;

@SuppressWarnings("serial")
public class RegistroYaExiste extends Exception {

    public RegistroYaExiste(String nomEdicion, String nickAsistente) {
        super("El registro para la edicion "
                + nomEdicion
                + " y el asistente "
                + nickAsistente
                + " ya existe.");
    }
}

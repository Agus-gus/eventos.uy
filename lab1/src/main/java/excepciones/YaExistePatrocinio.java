package excepciones;

@SuppressWarnings("serial")
public class YaExistePatrocinio extends Exception {

    public YaExistePatrocinio(String edicion) {
        super("Ya existe un patrocinio de la institución para la edición " + edicion);
    }

}
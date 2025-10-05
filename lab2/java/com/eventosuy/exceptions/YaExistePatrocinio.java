package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class YaExistePatrocinio extends Exception {

    public YaExistePatrocinio(String edicion) {
        super("Ya existe un patrocinio de la institución para la edición " + edicion);
    }

}
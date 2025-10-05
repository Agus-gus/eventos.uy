package java.com.eventosuy.model.controladores;

public class Factory {
    private Factory() {};

    public static IControladorUsuarios getIControladorUsuarios() {
        return new ControladorUsuarios();
    }

    public static IControladorEventos getIControladorEventos() {
        return new ControladorEventos();
    }
}

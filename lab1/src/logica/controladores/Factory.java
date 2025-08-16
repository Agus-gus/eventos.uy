package logica.controladores;

//TODO: singleton? ejemplo de swing tiene singleton para la factory pero no veo el porque, also confirm private constructor is ok
public class Factory {
    private Factory() {};

    public IControladorUsuarios getIControladorUsuarios() {
        return new ControladorUsuarios();
    }

    public IControladorEventos getIControladorEventos() {
        return new ControladorEventos();
    }
}

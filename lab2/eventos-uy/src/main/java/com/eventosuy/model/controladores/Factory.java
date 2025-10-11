package com.eventosuy.model.controladores;

//TODO: singleton? ejemplo de swing tiene singleton para la factory pero no veo el porque, also confirm private constructor is ok
public class Factory {
    private Factory() {
    }
    ;

    public static IControladorUsuarios getIControladorUsuarios() {
        return new ControladorUsuarios();
    }

    public static IControladorEventos getIControladorEventos() {
        return new ControladorEventos();
    }
}


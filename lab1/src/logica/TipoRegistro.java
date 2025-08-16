package logica;

import java.util.Map;

public class TipoRegistro {

    private String nombre;
    private String desc;
    private float costo;
    private int cupo;

    private Map<String, Registro> registros;     // KEY: ??
    private Map<String, Edicion> ediciones;      // KEY: nombre edicion
    private Map<String, Patrocinio> patrocinios; // KEY: ??
}

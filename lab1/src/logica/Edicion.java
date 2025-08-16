package logica;

import java.time.LocalDate;
import java.util.Map;

public class Edicion {

    private String nombre;
    private String sigla;
    private LocalDate inicio;
    private LocalDate fin;

    // Strings de forma provicional, se deberia cambiar a un DT o algo de eso maybe?
    private String ciudad;
    private String pais;

    private Map<String, Institucion> patrocinadores; // KEY: nombre de la institucion
    private Organizador organizador;
    private Map<String, TipoRegistro> tipos_reg; // KEY: nombre del tipo de registro
    private Evento evento;
    private Map<String, Asistente> asistentes; // KEY: nickname del asistente

}

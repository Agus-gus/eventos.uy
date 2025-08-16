package logica;

import java.time.LocalDate;
import java.util.Map;

public class Edicion {

    public String nombre;
    public String sigla;
    public LocalDate inicio;
    public LocalDate fin;

    // Strings de forma provicional, se deberia cambiar a un DT o algo de eso maybe?
    public String ciudad;
    public String pais;

    public Map<String, Institucion> patrocinadores; // KEY: nombre de la institucion
    public Organizador organizador;
    public Map<String, TipoRegistro> tipos_reg; // KEY: nombre del tipo de registro
    public Evento evento;
    public Map<String, Asistente> asistentes; // KEY: nickname del asistente

}

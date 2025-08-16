package logica.controladores;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import excepciones.EventoYaExiste;

public interface IControladorEventos {
    public void registrarEvento() throws EventoYaExiste;
    public List<String> listarEventos();
    public DTEvento getDTEvento(String nomEvento);
    public List<String> listarCategorias();
}

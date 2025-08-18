package logica.controladores;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import excepciones.EventoYaExiste;
import excepciones.EdicionYaExiste;
import excepciones.EventoNoExiste;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTCategoria;

public interface IControladorEventos {
    public void altaEvento(DTEvento evento) throws EventoYaExiste;
    public List<String> listarEventos();
    public DTEvento getDTEvento(String nomEvento) throws EventoNoExiste;
    public List<DTCategoria> listarCategorias();
    public void altaEdicion(DTEdicion evento) throws EdicionYaExiste;
}

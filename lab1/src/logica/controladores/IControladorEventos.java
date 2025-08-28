package logica.controladores;

import java.util.List;

import excepciones.CategoriaYaExiste;
import excepciones.EdicionNoExiste;
import excepciones.EdicionYaExiste;
import excepciones.EventoNoExiste;
import excepciones.EventoYaExiste;
import excepciones.OrganizadorNoExiste;
import excepciones.RegistroYaExiste;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;

public interface IControladorEventos {
	
    public void altaEdicion(DTEdicion evento) throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste;
    public void altaEvento(DTEvento evento) throws EventoYaExiste;
    public void altaCategoria(String nomCategoria) throws CategoriaYaExiste;

    public DTEdicion getEdicion(String nomEdicion) throws EdicionNoExiste;
    public DTEvento getEvento(String nomEvento) throws EventoNoExiste;

    public List<String> listarEventos();
    public List<String> listarEdiciones();
    public List<String> listarCategorias();
}

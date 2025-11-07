package logica.controladores;

import java.util.List;

import excepciones.CategoriaYaExiste;
import excepciones.EdicionNoExiste;
import excepciones.EdicionYaExiste;
import excepciones.EstadoNoExiste;
import excepciones.EventoNoExiste;
import excepciones.EventoYaExiste;
import excepciones.InstitucionNoExiste;
import excepciones.OrganizadorNoExiste;
import excepciones.PatrocinioNoExiste;
import excepciones.TipoRegistroNoExiste;
import excepciones.TipoRegistroYaExiste;
import excepciones.CostoRegistrosGratuitos;
import excepciones.YaExistePatrocinio;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTTipoRegistro;

public interface IControladorEventos {
	
    public void altaEdicion(DTEdicion evento) throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste;
    public void altaEvento(DTEvento evento) throws EventoYaExiste;
    public void altaCategoria(String nomCategoria) throws CategoriaYaExiste;
    public void altaTipoRegistro(DTTipoRegistro tipoRegistro) throws TipoRegistroYaExiste, EdicionNoExiste;
    public void altaPatrocinio(DTPatrocinio patrocinio) throws EdicionNoExiste, InstitucionNoExiste, TipoRegistroNoExiste, CostoRegistrosGratuitos, YaExistePatrocinio;

    public DTEdicion getEdicion(String nomEdicion) throws EdicionNoExiste;
    public DTEvento getEvento(String nomEvento) throws EventoNoExiste;
    public DTTipoRegistro getTipoRegistro(String nomEdicion, String tipoReg) throws EdicionNoExiste, TipoRegistroNoExiste;
    public DTPatrocinio getPatrocinio(String nomEdicion, String nomPatrocinio) throws EdicionNoExiste, PatrocinioNoExiste;

    public List<String> listarEventos();
    public List<String> listarEdiciones();
    public List<String> listarCategorias();

    public List<DTEvento> listarDTEventos();

	public void setEstado(String nombre_edicion, String estado) throws EdicionNoExiste, EstadoNoExiste;
    public void finalizarEvento(String nombre_evento) throws EventoNoExiste;
}

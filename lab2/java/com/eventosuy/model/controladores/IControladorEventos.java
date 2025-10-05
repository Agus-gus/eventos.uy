package java.com.eventosuy.model.controladores;

import java.util.List;

import java.com.eventosuy.exceptions.CategoriaYaExiste;
import java.com.eventosuy.exceptions.CostoRegistrosGratuitos;
import java.com.eventosuy.exceptions.EdicionNoExiste;
import java.com.eventosuy.exceptions.EdicionYaExiste;
import java.com.eventosuy.exceptions.EventoNoExiste;
import java.com.eventosuy.exceptions.EventoYaExiste;
import java.com.eventosuy.exceptions.InstitucionNoExiste;
import java.com.eventosuy.exceptions.OrganizadorNoExiste;
import java.com.eventosuy.exceptions.PatrocinioNoExiste;
import java.com.eventosuy.exceptions.TipoRegistroNoExiste;
import java.com.eventosuy.exceptions.TipoRegistroYaExiste;
import java.com.eventosuy.model.datatypes.DTEdicion;
import java.com.eventosuy.model.datatypes.DTEvento;
import java.com.eventosuy.model.datatypes.DTPatrocinio;
import java.com.eventosuy.model.datatypes.DTTipoRegistro;

public interface IControladorEventos {
	
    public void altaEdicion(DTEdicion evento) throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste;
    public void altaEvento(DTEvento evento) throws EventoYaExiste;
    public void altaCategoria(String nomCategoria) throws CategoriaYaExiste;
    public void altaTipoRegistro(DTTipoRegistro tipoRegistro) throws TipoRegistroYaExiste, EdicionNoExiste;
    public void altaPatrocinio(DTPatrocinio patrocinio) throws EdicionNoExiste, InstitucionNoExiste, TipoRegistroNoExiste, CostoRegistrosGratuitos;

    public DTEdicion getEdicion(String nomEdicion) throws EdicionNoExiste;
    public DTEvento getEvento(String nomEvento) throws EventoNoExiste;
    public DTTipoRegistro getTipoRegistro(String nomEdicion, String tipoReg) throws EdicionNoExiste, TipoRegistroNoExiste;
    public DTPatrocinio getPatrocinio(String nomEdicion, String nomPatrocinio) throws EdicionNoExiste, PatrocinioNoExiste;

    public List<String> listarEventos();
    public List<DTEvento> listarDTEventos();
    public List<String> listarEdiciones();
    public List<String> listarCategorias();
}

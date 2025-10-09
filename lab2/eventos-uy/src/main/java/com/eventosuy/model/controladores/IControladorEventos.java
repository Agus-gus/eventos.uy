package com.eventosuy.model.controladores;

import java.util.List;

import com.eventosuy.exceptions.CategoriaYaExiste;
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.EdicionYaExiste;
import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.EventoYaExiste;
import com.eventosuy.exceptions.InstitucionNoExiste;
import com.eventosuy.exceptions.OrganizadorNoExiste;
import com.eventosuy.exceptions.PatrocinioNoExiste;
import com.eventosuy.exceptions.TipoRegistroNoExiste;
import com.eventosuy.exceptions.TipoRegistroYaExiste;
import com.eventosuy.exceptions.CostoRegistrosGratuitos;

import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.datatypes.DTPatrocinio;
import com.eventosuy.model.datatypes.DTTipoRegistro;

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
    public List<String> listarEdiciones();
    public List<String> listarCategorias();

    public List<DTEvento> listarDTEventos();
}

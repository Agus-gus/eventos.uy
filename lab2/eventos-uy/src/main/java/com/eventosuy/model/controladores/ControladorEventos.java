package com.eventosuy.model.controladores;

import java.util.ArrayList;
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

import com.eventosuy.model.Categoria;
import com.eventosuy.model.Edicion;
import com.eventosuy.model.Evento;
import com.eventosuy.model.Institucion;
import com.eventosuy.model.ManejadorEventos;
import com.eventosuy.model.ManejadorUsuarios;
import com.eventosuy.model.Organizador;
import com.eventosuy.model.Patrocinio;
import com.eventosuy.model.TipoRegistro;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.datatypes.DTPatrocinio;
import com.eventosuy.model.datatypes.DTTipoRegistro;

public class ControladorEventos implements IControladorEventos {
    public ControladorEventos() {
    }
    
    public List<DTEvento> listarDTEventos() {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Evento[] eventos = manejadorEventos.getEventos();

        List<DTEvento> ret = new ArrayList<DTEvento>();
        if (eventos == null || eventos.length == 0)
            return ret;

        for (Evento evento : eventos)
            ret.add(evento.getDT());

        return ret;
    }

    public void altaTipoRegistro(DTTipoRegistro tipoRegistro)
            throws TipoRegistroYaExiste, EdicionNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(tipoRegistro.getEdicion());
        if (edicion == null)
            throw new EdicionNoExiste(tipoRegistro.getEdicion());

        DTTipoRegistro tipoRegistroRepetido = edicion.getTipoRegistro(tipoRegistro.getNombre());
        if (tipoRegistroRepetido != null)
            throw new TipoRegistroYaExiste(tipoRegistro.getNombre());

        TipoRegistro nuevoTipoRegistro = new TipoRegistro(tipoRegistro);
        edicion.addTipoRegistro(nuevoTipoRegistro);
    }

    public void altaEvento(DTEvento evento) throws EventoYaExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        if (manejadorEventos.getEvento(evento.getNombre()) != null)
            throw new EventoYaExiste(evento.getNombre());

        Evento eventoAlta = new Evento(evento);
        manejadorEventos.addEvento(eventoAlta);
    }

    public void altaEdicion(DTEdicion edicion) throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste {
        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        ManejadorUsuarios mUsuarios = ManejadorUsuarios.getInstancia();

        Edicion edicion_obj = mEventos.getEdicion(edicion.getNombre());
        if (edicion_obj != null)
            throw (new EdicionYaExiste(edicion.getNombre(), edicion.getEvento()));

        Evento evento = mEventos.getEvento(edicion.getEvento());
        if (evento == null) {
            throw new EventoNoExiste(edicion.getEvento());
        }

        Organizador organizador = mUsuarios.getOrganizador(edicion.getOrganizador());
        if (organizador == null) {
            throw new OrganizadorNoExiste(edicion.getOrganizador());
        }

        edicion_obj = new Edicion(edicion);
        evento.addEdicion(edicion_obj);
        organizador.addEdicion(edicion_obj);

        mEventos.addEdicion(edicion_obj);
    }

    public void altaCategoria(String nomCategoria) throws CategoriaYaExiste {
        ManejadorEventos manejadorEvt = ManejadorEventos.getInstancia();
        if (manejadorEvt.getCategoria(nomCategoria) != null)
            throw new CategoriaYaExiste(nomCategoria);

        Categoria categoria = new Categoria(nomCategoria);
        manejadorEvt.addCategoria(categoria);
    }

    public void altaPatrocinio(DTPatrocinio patrocinio)
            throws EdicionNoExiste, InstitucionNoExiste, TipoRegistroNoExiste, CostoRegistrosGratuitos {
        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        ManejadorUsuarios mUsuarios = ManejadorUsuarios.getInstancia();

        Edicion edicion = mEventos.getEdicion(patrocinio.getEdicion());
        if (edicion == null)
            throw new EdicionNoExiste(patrocinio.getEdicion());

        Institucion institucion = mUsuarios.getInstitucion(patrocinio.getInstitucion());
        if (institucion == null)
            throw new InstitucionNoExiste(patrocinio.getInstitucion());

        TipoRegistro tipoRegistro = edicion.getTipoRegistroObj(patrocinio.getTipoRegistro());
        if (tipoRegistro == null)
            throw new TipoRegistroNoExiste(patrocinio.getTipoRegistro());

        Float costoRegistros = patrocinio.getCantidadRegistros() * tipoRegistro.getCosto();
        Float montoMaximo = patrocinio.getMonto() * 0.2f;
        if (costoRegistros > montoMaximo)
            throw new CostoRegistrosGratuitos(patrocinio.getMonto());

        Patrocinio patrocinio_obj = new Patrocinio(patrocinio);
        edicion.addPatricinio(patrocinio_obj);
        institucion.addPatrocinio(patrocinio_obj);
        tipoRegistro.addPatrocinio(patrocinio_obj);
    }

    public List<String> listarEventos() {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Evento[] eventos = manejadorEventos.getEventos();

        List<String> ret = new ArrayList<String>();
        if (eventos == null || eventos.length == 0)
            return ret;

        for (Evento evento : eventos)
            ret.add(evento.getNombre());

        return ret;
    }

    public DTEvento getEvento(String nomEvento) throws EventoNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Evento evento = manejadorEventos.getEvento(nomEvento);
        
        if (evento == null)
        	throw new EventoNoExiste(nomEvento);

        return evento.getDT();
    }

    public List<String> listarCategorias() {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        List<Categoria> categorias = manejadorEventos.getCategorias();
        if (categorias == null || categorias.isEmpty())
            return new ArrayList<>();

        List<String> categorias_str = new ArrayList<>();
        for (Categoria categoria : categorias)
            categorias_str.add(categoria.getNombre());
        return categorias_str;
    }

    public DTTipoRegistro getTipoRegistro(String nombreEdicion, String tipoRegistro)
            throws EdicionNoExiste, TipoRegistroNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(nombreEdicion);

        if (edicion == null)
            throw new EdicionNoExiste(nombreEdicion);

        DTTipoRegistro tipo = edicion.getTipoRegistro(tipoRegistro);
        if (tipo == null)
            throw new TipoRegistroNoExiste(tipoRegistro);

        return tipo;
    }

    public DTEdicion getEdicion(String nomEdicion) throws EdicionNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(nomEdicion);

        if (edicion == null)
            throw new EdicionNoExiste(nomEdicion);

        return edicion.getDT();
    }

    public DTPatrocinio getPatrocinio(String nomEdicion, String nomPatrocinio) throws EdicionNoExiste, PatrocinioNoExiste {
    	ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();

    	Edicion edicion = manejadorEventos.getEdicion(nomEdicion);
    	if (edicion == null) {
    		throw new EdicionNoExiste(nomEdicion);
    	}
    	
    	Patrocinio patrocinio = edicion.getPatrocinios().get(nomPatrocinio);
    	if (patrocinio == null) {
    		throw new PatrocinioNoExiste(nomEdicion, nomPatrocinio);
    	}
    	
    	return patrocinio.getDT();
    }

    public List<String> listarEdiciones() {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion[] ediciones = manejadorEventos.getEdiciones();

        List<String> ret = new ArrayList<String>();
        if (ediciones == null || ediciones.length == 0)
            return ret;

        for (Edicion edicion : ediciones)
            ret.add(edicion.getNombre());

        return ret;
    }

    public List<DTEvento> listarDtEventos() {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Evento[] eventos = manejadorEventos.getEventos();

        List<DTEvento> ret = new ArrayList<DTEvento>();
        if (eventos == null || eventos.length == 0)
            return ret;

        for (Evento evento : eventos)
            ret.add(evento.getDT());

        return ret;
    }
}

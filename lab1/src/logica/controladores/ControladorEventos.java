package logica.controladores;

import java.util.ArrayList;
import java.util.List;

import excepciones.CategoriaYaExiste;
import excepciones.EdicionNoExiste;
import excepciones.EdicionYaExiste;
import excepciones.EventoYaExiste;
import excepciones.TipoRegistroNoExiste;
import excepciones.TipoRegistroYaExiste;

import logica.Categoria;
import logica.Edicion;
import logica.Evento;
import logica.ManejadorEventos;
import logica.ManejadorUsuarios;
import logica.TipoRegistro;
import logica.datatypes.DTCategoria;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTTipoRegistro;

public class ControladorEventos implements IControladorEventos {
    public ControladorEventos() {
    }

    public void altaTipoRegistro(DTTipoRegistro tipoRegistro, String nombreEvento, String nombreEdicion)
            throws TipoRegistroYaExiste, EdicionNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(nombreEdicion);
        if (edicion == null) {
            throw new EdicionNoExiste(nombreEdicion);
        }
        DTTipoRegistro tipoRegistroRepetido = edicion.getTipoRegistro(tipoRegistro.getNombre());
        if (tipoRegistroRepetido != null) {
            throw new TipoRegistroYaExiste(tipoRegistro.getNombre());
        }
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
    
    public void altaEdicion(DTEdicion edicion) throws EdicionYaExiste {
        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        ManejadorUsuarios mUsuarios = ManejadorUsuarios.getInstancia();
        
        Edicion edicion_obj = mEventos.getEdicion(edicion.getNombre());
        if (edicion_obj != null)
            throw (new EdicionYaExiste(edicion.getNombre(), edicion.getEvento()));

        edicion_obj = new Edicion(edicion);
        mEventos.getEvento(edicion.getEvento()).addEdicion(edicion_obj);
        mUsuarios.getOrganizador(edicion.getOrganizador()).addEdicion(edicion_obj);
        
        mEventos.addEdicion(edicion_obj);
    }
    
    public void altaCategoria(String nomCategoria) throws CategoriaYaExiste {
    	ManejadorEventos manejadorEvt = ManejadorEventos.getInstancia();
    	if (manejadorEvt.getCategoria(nomCategoria) != null) {
    		throw new CategoriaYaExiste(nomCategoria);
    	}
    	Categoria categoria = new Categoria(nomCategoria);
    	manejadorEvt.addCategoria(categoria);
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

    public DTEvento getEvento(String nomEvento) {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Evento evento = manejadorEventos.getEvento(nomEvento);
        
        return evento == null ? null : evento.getDT();
    }

    public List<DTCategoria> listarCategorias() {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        List<Categoria> categorias = manejadorEventos.getCategorias();
        if (categorias == null || categorias.isEmpty()) {
            return new ArrayList<>();
        }
        List<DTCategoria> dtCategorias = new ArrayList<>();
        for (Categoria categoria : categorias) {
            if (categoria != null) {
                DTCategoria dt = categoria.getDT();
                if (dt != null) {
                    dtCategorias.add(dt);
                }
            }
        }
        return dtCategorias;
    }

    public Categoria getCategoria(String nombreCategoria) {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        return manejadorEventos.getCategoria(nombreCategoria);
    }

    public DTTipoRegistro consultarTipoRegistro(String nombreEdicion, String tipoRegistro)
            throws EdicionNoExiste, TipoRegistroNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(nombreEdicion);

        if (edicion == null) {
            throw new EdicionNoExiste(nombreEdicion);
        }
        DTTipoRegistro tipo = edicion.getTipoRegistro(tipoRegistro);
        if (tipo == null) {
            throw new TipoRegistroNoExiste(tipoRegistro);
        }
        return tipo;
    }

    public DTEdicion getEdicion(String nomEdicion) throws EdicionNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(nomEdicion);

        if (edicion == null) {
            throw new EdicionNoExiste(nomEdicion);
        }
        return edicion.getDT();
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

}

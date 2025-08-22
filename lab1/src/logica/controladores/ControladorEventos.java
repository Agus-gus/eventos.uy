package logica.controladores;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import logica.Categoria;
import logica.Edicion;
import logica.Evento;
import logica.ManejadorEventos;
import logica.ManejadorUsuarios;
import logica.TipoRegistro;

import logica.datatypes.DTTipoRegistro;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTCategoria;
import excepciones.EventoYaExiste;
import excepciones.EdicionYaExiste;
import excepciones.EdicionNoExiste;
import excepciones.TipoRegistroYaExiste;
import excepciones.UsuarioNoExiste;
import excepciones.TipoRegistroNoExiste;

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
        if (manejadorEventos.getEvento(evento.getNombre()) != null) {
            throw new EventoYaExiste(evento.getNombre());
        }
        Evento eventoAlta = new Evento(evento);
        manejadorEventos.addEvento(eventoAlta);
    }

    public List<String> listarEventos() {
        return null;
    }

    public DTEvento getEvento(String nomEvento) {
        return null;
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

    public void altaEdicion(DTEdicion edicion) throws EdicionYaExiste {
        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        Edicion edicion_obj = mEventos.getEdicion(edicion.getNombre());
        if (edicion_obj != null)
            throw (new EdicionYaExiste(edicion.getNombre(), edicion.getEvento()));

        mEventos.addEdicion(new Edicion(edicion));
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

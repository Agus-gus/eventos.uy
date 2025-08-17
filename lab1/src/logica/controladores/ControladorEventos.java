package logica.controladores;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import logica.Edicion;
import logica.ManejadorEventos;
import logica.ManejadorUsuarios;
import logica.TipoRegistro;

import logica.datatypes.DTTipoRegistro;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTRegistro;
import excepciones.EventoYaExiste;
import excepciones.EdicionYaExiste;
import excepciones.EdicionNoExiste;
import excepciones.TipoRegistroYaExiste;
import excepciones.UsuarioNoExiste;

public class ControladorEventos implements IControladorEventos {
    public ControladorEventos() {
    }

    public void altaTipoRegistro(DTTipoRegistro tipoRegistro, String nombreEvento, String nombreEdicion) throws TipoRegistroYaExiste, EdicionNoExiste {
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

    public void altaEvento() throws EventoYaExiste {
    }

    public List<String> listarEventos() {
        return null;
    }

    public DTEvento getDTEvento(String nomEvento) {
        return null;
    }

    public List<String> listarCategorias() {
        return null;
    }

    public void altaEdicion(DTEdicion edicion) throws EdicionYaExiste {
        ManejadorEventos mEventos = ManejadorEventos.getInstancia();
        Edicion edicion_obj = mEventos.getEdicion(edicion.getNombre());
        if (edicion_obj != null)
            throw(new EdicionYaExiste(edicion.getNombre(), edicion.getEvento()));

        mEventos.addEdicion(new Edicion(edicion));
    }

    public DTEdicion consultarTipoRegistro(String nombreEdicion) throws EdicionNoExiste {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        Edicion edicion = manejadorEventos.getEdicion(nombreEdicion);
        if (edicion == null) {
            throw new EdicionNoExiste(nombreEdicion);
        }
        return edicion.getDT();
    }

}

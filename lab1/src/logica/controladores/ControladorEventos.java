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
import logica.TipoRegistro;

import logica.datatypes.DTTipoRegistro;

import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;

import excepciones.EventoYaExiste;
import excepciones.EdicionYaExiste;
import excepciones.EventoNoExiste;

public class ControladorEventos implements IControladorEventos {
    public ControladorEventos() {
    }

    public void altaTipoRegistro(DTTipoRegistro tipoRegistro, String nombreEvento, String nombreEdicion) {
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        try {
            Edicion edicion = manejadorEventos.getEdicionEvento(nombreEvento, nombreEdicion);
            DTTipoRegistro tipoRegistroRepetido = edicion.getTipoRegistro(tipoRegistro.getNombre());
            if (tipoRegistroRepetido != null) {
                throw new TipoRegistroRepetido(tipoRegistro.getNombre());
            }
            TipoRegistro nuevoTipoRegistro = new TipoRegistro(tipoRegistro);
            edicion.addTipoRegistro(nuevoTipoRegistro);
        } catch (EventoNoExiste e) {

        } catch (EdicionNoExiste e) {
        }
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
}

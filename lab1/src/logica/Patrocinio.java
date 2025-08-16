package logica;

import logica.datatypes.enumerados.NivelPatrocinio;

import java.time.LocalDate;
import java.util.Map;

public class Patrocinio {
    private int codigo;
    private LocalDate fecha;
    private float monto;
    private int cant_reg;
    private NivelPatrocinio nivel;

    private Institucion institucion;
    private Edicion edicion;

    private Map<String, Registro> registros;

    private TipoRegistro tipo_reg;
}

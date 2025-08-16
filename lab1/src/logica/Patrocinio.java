package logica;

import java.time.LocalDate;
import java.util.Map;

public class Patrocinio {
    public int codigo;
    public LocalDate fecha;
    public float monto;
    public int cant_reg;
    public NivelPatrocinio nivel;

    public Institucion institucion;
    public Edicion edicion;

    public Map<String, Registro> registros;

    public TipoRegistro tipo_reg;
}

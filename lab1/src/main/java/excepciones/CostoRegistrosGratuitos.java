package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "CostoRegistrosGratuitos")
public class CostoRegistrosGratuitos extends Exception {

    private static final long serialVersionUID = 1L;

    public CostoRegistrosGratuitos(float monto) {
        super("El costo de los registros gratuitos a otorgar supera el 20% de " + monto);
    }

}
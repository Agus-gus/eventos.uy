package java.com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class CostoRegistrosGratuitos extends Exception {

    public CostoRegistrosGratuitos(float monto) {
        super("El costo de los registros gratuitos a otorgar supera el 20% de " + monto);
    }

}
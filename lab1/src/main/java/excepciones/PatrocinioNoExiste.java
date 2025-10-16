package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "PatrocinioNoExiste")
public class PatrocinioNoExiste extends Exception {

    private static final long serialVersionUID = 1L;

    public PatrocinioNoExiste(String nomTipoRegistro, String nomInstitucion) {
        super("El patrocinio de la institucion " + nomInstitucion + " al tipo de registro " + nomTipoRegistro + " no existe.");
    }
}

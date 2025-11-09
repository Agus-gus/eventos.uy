
package publicar;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para EstadoEdicion.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>
 * &lt;simpleType name="EstadoEdicion"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="INGRESADA"/&gt;
 *     &lt;enumeration value="RECHAZADA"/&gt;
 *     &lt;enumeration value="ACEPTADA"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "EstadoEdicion")
@XmlEnum
public enum EstadoEdicion {

    INGRESADA,
    RECHAZADA,
    ACEPTADA;

    public String value() {
        return name();
    }

    public static EstadoEdicion fromValue(String v) {
        return valueOf(v);
    }

}

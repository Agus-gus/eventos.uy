package logica.enums;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NivelPatrocinio")
public enum NivelPatrocinio {
    Platino,
    Oro,
    Plata,
    Bronce;

    public static NivelPatrocinio parseNivel(String arg) {
        switch (arg) {
            case "Platino": return Platino;
            case "Oro": return Oro;
            case "Plata": return Plata;
            case "Bronce": return Bronce;
        }

        return null;
    }
}

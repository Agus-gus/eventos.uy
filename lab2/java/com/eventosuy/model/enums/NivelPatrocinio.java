package java.com.eventosuy.model.enums;

public enum NivelPatrocinio {
    Platino,
    Oro,
    Plata,
    Bronce;

    public static NivelPatrocinio parseNivel (String arg) {
        switch (arg) {
            case "Platino": return Platino;
            case "Oro": return Oro;
            case "Plata": return Plata;
            case "Bronce": return Bronce;
        }

        return null;
    }
}

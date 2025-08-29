package logica.enums;

public enum NivelPatrocinio {
    Platino,
    Oro,
    Plata,
    Bronce;

    public static NivelPatrocinio parseNivel (String arg) {
        switch (arg) {
            case "platino": return Platino;
            case "oro": return Oro;
            case "plata": return Plata;
            case "bronce": return Bronce;
        }

        return null;
    }
}

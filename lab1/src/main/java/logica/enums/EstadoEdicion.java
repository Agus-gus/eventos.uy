package logica.enums;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlEnum
@XmlType(name = "EstadoEdicion")
public enum EstadoEdicion {
	INGRESADA,
	RECHAZADA,
	ACEPTADA;
	
	@Override
	public String toString() {

		switch (this) {
		case INGRESADA:
			return "Ingresada";
		case RECHAZADA:
			return "Rechazada";
		case ACEPTADA:
			return "Aceptada";
		default:
			return null;
		}
	}
	
	public static EstadoEdicion parseString(String input) {
		
		input = input.toLowerCase();
		
		switch (input) {
		case "ingresada":
			return EstadoEdicion.INGRESADA;
		case "rechazada":
			return EstadoEdicion.RECHAZADA;
		case "aceptada":
			return EstadoEdicion.ACEPTADA;
		default:
			return null;
		}
	}
}
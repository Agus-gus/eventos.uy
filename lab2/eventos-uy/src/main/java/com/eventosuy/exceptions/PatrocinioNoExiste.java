package com.eventosuy.exceptions;

@SuppressWarnings("serial")
public class PatrocinioNoExiste extends Exception {

	public PatrocinioNoExiste(String nomTipoRegistro, String nomInstitucion) {
		super("El patrocinio de la institucion " + nomInstitucion + " al tipo de registro " + nomTipoRegistro + " no existe.");
	}
}

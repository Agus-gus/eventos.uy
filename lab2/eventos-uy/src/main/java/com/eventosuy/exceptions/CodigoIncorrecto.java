package com.eventosuy.exceptions;

public class CodigoIncorrecto extends Exception {

	public CodigoIncorrecto(String tipo_registro, String codigo) {
		super("El tipo de registro " + tipo_registro + " no tiene un patrocinio asociado al codigo " + codigo);
	}
}

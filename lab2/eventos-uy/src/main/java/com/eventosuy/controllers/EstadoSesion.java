package com.eventosuy.controllers;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlEnum
@XmlType(name = "EstadoSesion")
public enum EstadoSesion {
    NO_LOGIN, // nunca intentó iniciar sesión
    LOGIN_CORRECTO, // tiene la sesión iniciada
    LOGIN_INCORRECTO // le erro a la sesión al menos una vez
}

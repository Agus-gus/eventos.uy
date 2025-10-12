package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import excepciones.EventoNoExiste;
import excepciones.EdicionNoExiste;
import excepciones.PatrocinioNoExiste;

import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;

import logica.datatypes.DTUsuario;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTEvento;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTPatrocinio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/consultaPatrocinio")
public class ConsultaPatrocinio extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaPatrocinio() 
	{
		super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException 
	{
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
        IControladorEventos ICE = Factory.getIControladorEventos();

        DTEdicion edicion = (DTEdicion) request.getAttribute("edicion");
        List<String> instituciones = edicion.getPatrocinios();
        request.setAttribute("instituciones", instituciones);

        try {
            DTEvento evento = ICE.getEvento(edicion.getEvento());
            request.setAttribute("evento", evento);
        } catch (EventoNoExiste e) {
            request.setAttribute("error", "No se encontró el evento.");
        }

        String institucionSeleccionada = request.getParameter("institucion");

        if (institucionSeleccionada != null && !institucionSeleccionada.isEmpty()) {
            try {
                DTPatrocinio patrocinio = ICE.getPatrocinio(edicion.getNombre(), institucionSeleccionada);
                request.setAttribute("patrocinio", patrocinio);
            } catch (EdicionNoExiste e) {
                request.setAttribute("error", "No se encontró la edición.");
            } catch (PatrocinioNoExiste e) {
                request.setAttribute("error", "No se encontró el patrocinio.");
            }
        }

        request.setAttribute("edicion", edicion);

        request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
    }
}
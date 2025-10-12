package com.eventosuy.controllers;

import java.io.IOException;
import java.util.List;

import excepciones.EventoNoExiste;
import excepciones.EdicionNoExiste;
import excepciones.PatrocinioNoExiste;

import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;

import logica.datatypes.DTEvento;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTPatrocinio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/consultaPatrocinio")
public class ConsultaPatrocinio extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaPatrocinio() 
	{
		super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
        try {    
            IControladorUsuarios ICU = Factory.getIControladorUsuarios();
            IControladorEventos ICE = Factory.getIControladorEventos();

            String nombreEdicion = (String) request.getAttribute("edicion");
            DTEdicion edicion = ICE.getEdicion(nombreEdicion);

            List<String> instituciones = edicion.getPatrocinios();
            request.setAttribute("instituciones", instituciones);

            DTEvento evento = ICE.getEvento(edicion.getEvento());
            request.setAttribute("evento", evento);

            String institucionSeleccionada = request.getParameter("institucion");

            if (institucionSeleccionada != null && !institucionSeleccionada.isEmpty()) {
                DTPatrocinio patrocinio = ICE.getPatrocinio(edicion.getNombre(), institucionSeleccionada);
                request.setAttribute("patrocinio", patrocinio);
            }

            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        } catch (EdicionNoExiste e) {
            request.setAttribute("error", "No se encontró la edición.");
            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        } catch (EventoNoExiste e) {
            request.setAttribute("error", "No se encontró el evento.");
            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        } catch (PatrocinioNoExiste e) {
            request.setAttribute("error", "No se encontró el patrocinio.");
            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
    }
}
package com.eventosuy.controllers;

import java.io.IOException;
import java.util.List;
import java.net.URL;

import publicar.EventoNoExiste_Exception;
import publicar.EdicionNoExiste_Exception;
import publicar.PatrocinioNoExiste_Exception;

import publicar.DtEvento;
import publicar.DtEdicion;
import publicar.DtPatrocinio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.BindingProvider;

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
			String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

            String nombreEdicion = request.getParameter("edicion");
            DtEdicion edicion = port.getEdicion(nombreEdicion);
            request.setAttribute("edicion", edicion);

            List<String> instituciones = edicion.getPatrocinios();
            request.setAttribute("instituciones", instituciones);

            DtEvento evento = port.getEvento(edicion.getEvento());
            request.setAttribute("evento", evento);

            String institucionSeleccionada = request.getParameter("institucion");

            if (institucionSeleccionada != null && !institucionSeleccionada.isEmpty()) {
                DtPatrocinio patrocinio = port.getPatrocinio(edicion.getNombre(), institucionSeleccionada);
                request.setAttribute("patrocinio", patrocinio);
            }

            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        } catch (EdicionNoExiste_Exception e) {
            request.setAttribute("error", "No se encontró la edición.");
            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        } catch (EventoNoExiste_Exception e) {
            request.setAttribute("error", "No se encontró el evento.");
            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        } catch (PatrocinioNoExiste_Exception e) {
            request.setAttribute("error", "No se encontró el patrocinio.");
            request.getRequestDispatcher("/WEB-INF/patrocinio/consultaPatrocinio.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
    }
}
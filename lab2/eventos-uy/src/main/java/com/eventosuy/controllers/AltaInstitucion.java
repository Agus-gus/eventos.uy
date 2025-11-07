package com.eventosuy.controllers;

import java.io.IOException;
import java.net.URL;

import publicar.InstitucionYaExiste_Exception;
import publicar.DtInstitucion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@SuppressWarnings("serial")
@WebServlet("/altaInstitucion")
public class AltaInstitucion extends HttpServlet {

	public AltaInstitucion() {
		super();
	}

	public static EstadoSesion getEstadoSesion(HttpServletRequest request) {
		return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		request
			.getRequestDispatcher("/WEB-INF/institucion/altaInstitucion.jsp")
			.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		HttpSession session = request.getSession();
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

		DtInstitucion institucion = new DtInstitucion();

		institucion.setNombre(request.getParameter("nombre"));
		institucion.setDescripcion(request.getParameter("descripcion"));
		institucion.setLink(request.getParameter("link"));
		institucion.setImage(request.getParameter("image"));
		//TODO: save the image properly

		try {
			port.altaInstitucion(institucion);
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (InstitucionYaExiste_Exception e) {
			saveFormData(request);
			session.setAttribute("error", "La institucion ya existe.");
			request.getRequestDispatcher("/WEB-INF/institucion/altaInstitucion.jsp").forward(request, response);
		}
	}
	
	private void saveFormData(HttpServletRequest request) {
	    request.setAttribute("nombre", request.getParameter("nombre"));
	    request.setAttribute("descripcion", request.getParameter("descripcion"));
	    request.setAttribute("link", request.getParameter("link"));
	}
}

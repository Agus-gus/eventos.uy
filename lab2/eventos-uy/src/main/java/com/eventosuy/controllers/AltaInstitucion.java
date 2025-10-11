package com.eventosuy.controllers;

import java.io.IOException;

import com.eventosuy.exceptions.InstitucionYaExiste;
import com.eventosuy.model.EstadoSesion;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTInstitucion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();

		DTInstitucion institucion = new DTInstitucion();

		institucion.setNombre(request.getParameter("nombre"));
		institucion.setDescripcion(request.getParameter("descripcion"));
		institucion.setLink(request.getParameter("link"));
		institucion.setImage(request.getParameter("image"));
		//TODO: save the image properly

		try {
			ICU.altaInstitucion(institucion);
			response.sendRedirect("/eventos-uy/home");
		} catch (InstitucionYaExiste e) {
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

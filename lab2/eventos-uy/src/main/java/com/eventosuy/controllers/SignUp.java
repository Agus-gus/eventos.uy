package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import excepciones.InstitucionNoExiste;
import excepciones.UsuarioEmailRepetido;
import excepciones.UsuarioNicknameRepetido;
import logica.enums.EstadoSesion;
import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/sign-up")
public class SignUp extends HttpServlet {

	public SignUp() {
		super();
	}

	public static EstadoSesion getEstadoSesion(HttpServletRequest request) {
		return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		EstadoSesion estado = getEstadoSesion(request);	
		if (estado != null && estado.equals(EstadoSesion.LOGIN_CORRECTO)) {
			response.sendRedirect("/eventos-uy/home");
			return;
		}
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		List<String> instituciones = ICU.listarInstituciones();
		request.setAttribute("instituciones", instituciones);
		
		request
			.getRequestDispatcher("/WEB-INF/login/signup.jsp")
			.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		HttpSession session = request.getSession();
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();

		DTUsuario usuario;

		String rol = request.getParameter("rol");
		if (rol != null && rol.equals("asistente")) {
			DTAsistente asistente = new DTAsistente();
			asistente.setApellido(request.getParameter("apellido"));
			LocalDate fechaNac = LocalDate.parse(request.getParameter("nacimiento"));
			asistente.setFechaNacimiento(fechaNac);
			if (request.getParameter("institucion").equals("") || request.getParameter("institucion").equals("Seleccione una institucion")) {
				asistente.setInstitucion(null);
			} else {
				asistente.setInstitucion(request.getParameter("institucion"));
			}
			usuario = asistente;
		} else {
			DTOrganizador organizador = new DTOrganizador();
			organizador.setDescripcion(request.getParameter("descripcion"));
			organizador.setLink(request.getParameter("link"));
			usuario = organizador;
		}
		usuario.setNickname(request.getParameter("nickname"));
		usuario.setEmail(request.getParameter("email"));
		usuario.setNombre(request.getParameter("nombre"));
		usuario.setPassword(request.getParameter("password"));
		usuario.setImage(request.getParameter("image"));	

		try {
			ICU.altaUsuario(usuario);
			session.setAttribute("estado_sesion", EstadoSesion.LOGIN_CORRECTO);
			session.setAttribute("usuario", usuario);
			response.sendRedirect("/eventos-uy/home");
		} catch (UsuarioNicknameRepetido e) {
			saveFormData(request);
			request.setAttribute("error", "El nickname ya esta en uso");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		} catch (UsuarioEmailRepetido e) {
			saveFormData(request);
			request.setAttribute("error", "El email ya esta en uso");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		} catch (InstitucionNoExiste e) {
			saveFormData(request);
			request.setAttribute("error", "La institucion no existe.");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		}
	}
	
	private void saveFormData(HttpServletRequest request) {
	    request.setAttribute("rol", request.getParameter("rol"));
	    request.setAttribute("nickname", request.getParameter("nickname"));
	    request.setAttribute("email", request.getParameter("email"));
	    request.setAttribute("nombre", request.getParameter("nombre"));
	    request.setAttribute("apellido", request.getParameter("apellido"));
	    request.setAttribute("nacimiento", request.getParameter("nacimiento"));
	    request.setAttribute("institucion", request.getParameter("institucion"));
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
	    List<String> instituciones = ICU.listarInstituciones();
	    request.setAttribute("instituciones", instituciones);
	    request.setAttribute("descripcion", request.getParameter("descripcion"));
	    request.setAttribute("link", request.getParameter("link"));
	}
}

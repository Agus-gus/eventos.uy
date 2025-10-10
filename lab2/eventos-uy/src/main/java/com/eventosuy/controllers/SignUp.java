package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import com.eventosuy.model.EstadoSesion;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.datatypes.DTAsistente;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.exceptions.UsuarioNicknameRepetido;
import com.eventosuy.exceptions.InstitucionNoExiste;
import com.eventosuy.exceptions.UsuarioEmailRepetido;
import com.eventosuy.exceptions.InstitucionNoExiste;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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

		String esAsistente = request.getParameter("rolAsistente");
		if (esAsistente != null && esAsistente.equals("on")) {
			DTAsistente asistente = new DTAsistente();
			asistente.setApellido(request.getParameter("apellido"));
			LocalDate fechaNac = LocalDate.parse(request.getParameter("nacimiento"));
			asistente.setFechaNacimiento(fechaNac);
			asistente.setInstitucion(request.getParameter("institucion"));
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
			request.setAttribute("error", "UsuarioNicknameRepetido");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		} catch (UsuarioEmailRepetido e) {
			request.setAttribute("error", "UsuarioEmailRepetido");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		} catch (InstitucionNoExiste e) {
			request.setAttribute("error", "InstitucionNoExiste");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		}
	}
}

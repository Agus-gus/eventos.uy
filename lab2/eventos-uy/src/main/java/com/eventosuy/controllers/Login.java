package com.eventosuy.controllers;

import java.io.IOException;

import excepciones.UsuarioNoExiste;
import logica.enums.EstadoSesion;
import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public Login() {
		super();
	}

	public static EstadoSesion getEstadoSesion(HttpServletRequest request) {
		return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
	}
	
	private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession();
		String login = req.getParameter("login");
		String psswd = req.getParameter("passwd");
		
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		
		DTUsuario usuario;
		try {
			 usuario = ICU.getUsuario(login);		
		} catch (UsuarioNoExiste e) {
			try {
				usuario = ICU.getUsuarioEmail(login);
			} catch(UsuarioNoExiste ex) {
				usuario = null;
			}
		}

		if (usuario == null) {
			req.setAttribute("error", "UsuarioNoExiste");
			session.setAttribute("estado_sesion", EstadoSesion.LOGIN_INCORRECTO);
			req.getRequestDispatcher("/WEB-INF/login/index.jsp").forward(req, resp);
		}

		if (usuario.getPassword() != null && usuario.getPassword().equals(psswd)) {
			session.setAttribute("estado_sesion", EstadoSesion.LOGIN_CORRECTO);

			String error = (String) session.getAttribute("error");
			if (error != null && ( error.equals("ContrasenaIncorrecta") || error.equals("UsuarioNoExiste"))) {
				session.setAttribute("error", null);
			}

			session.setAttribute("usuario", usuario);
			resp.sendRedirect("/eventos-uy/home");
			return;
		} else {
			req.setAttribute("error", "ContrasenaIncorrecta");
			session.setAttribute("estado_sesion", EstadoSesion.LOGIN_INCORRECTO);
			req.getRequestDispatcher("/WEB-INF/login/index.jsp").forward(req, resp);
		}
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");

		if (estado != null && estado.equals(EstadoSesion.LOGIN_CORRECTO)) {
			response.sendRedirect("/eventos-uy/home");
			return;
		}
		
		request
			.getRequestDispatcher("/WEB-INF/login/index.jsp")
			.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}
	
	/*
	 * NOTE: No recuerdo si esto lo haciamos asi o que onda
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		// Cerrar Sesion
		HttpSession session = request.getSession(false);
		Object init_datos = session.getAttribute("init_datos");
		
		if (session != null) {
			EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");

			if (estado.equals(EstadoSesion.LOGIN_CORRECTO)) {
				session.invalidate();
			}
		}

		session = request.getSession();
		session.setAttribute("init_datos", init_datos);
		session.setAttribute("estado_sesion", EstadoSesion.NO_LOGIN);

		response.sendRedirect("/eventos-uy/home");
	}
}

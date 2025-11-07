package com.eventosuy.controllers;

import java.io.IOException;
import java.net.URL;

import publicar.UsuarioNoExiste_Exception;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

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
		
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		
		DtUsuario usuario;
		try {
			 usuario = port.getUsuario(login);		
		} catch (UsuarioNoExiste_Exception e) {
			try {
				usuario = port.getUsuarioEmail(login);
			} catch(UsuarioNoExiste_Exception  ex) {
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
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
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
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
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

		response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	}
}
